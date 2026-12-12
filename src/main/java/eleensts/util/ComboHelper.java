package eleensts.util;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.RemoveSpecificPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.powers.AbstractPower;
import eleensts.powers.ComboStatePower;
import eleensts.powers.FlowStatePower;
import eleensts.powers.StanceDancerPower;

public class ComboHelper {
    public static int getStep(AbstractPlayer p) {
        if (p == null) {
            return 0;
        }
        AbstractPower power = p.getPower(ComboStatePower.POWER_ID);
        return power != null ? power.amount : 0;
    }

    public static boolean isAtStep(AbstractPlayer p, int step) {
        return getStep(p) == step;
    }

    public static boolean isPlayerAtStep(int step) {
        return AbstractDungeon.player != null && isAtStep(AbstractDungeon.player, step);
    }

    /**
     * Called by Combo 1 Openers: sets Combo Step to 1.
     */
    public static void setStep1(AbstractPlayer p) {
        setStep(p, 1);
    }

    /**
     * Called by Combo 2 Bridges when at Combo Step 1: advances to Step 2 and triggers Combo powers.
     */
    public static void advanceToStep2(AbstractPlayer p) {
        setStep(p, 2);
        triggerStanceDancer(p);
    }

    /**
     * Called by Combo 3 Finishers when at Combo Step 2: resets Combo and triggers Combo/Finisher powers.
     */
    public static void finishCombo(AbstractPlayer p) {
        AbstractDungeon.actionManager.addToBottom(
                new RemoveSpecificPowerAction(p, p, ComboStatePower.POWER_ID));
        triggerStanceDancer(p);
        AbstractPower flow = p.getPower(FlowStatePower.POWER_ID);
        if (flow instanceof FlowStatePower) {
            ((FlowStatePower) flow).onComboFinish();
        }
    }

    private static void setStep(AbstractPlayer p, int step) {
        AbstractDungeon.actionManager.addToBottom(new AbstractGameAction() {
            @Override
            public void update() {
                AbstractPower existing = p.getPower(ComboStatePower.POWER_ID);
                if (existing instanceof ComboStatePower) {
                    ((ComboStatePower) existing).setStep(step);
                    existing.flash();
                } else {
                    addToTop(new ApplyPowerAction(p, p, new ComboStatePower(p, step), step));
                }
                this.isDone = true;
            }
        });
    }

    private static void triggerStanceDancer(AbstractPlayer p) {
        AbstractPower dancer = p.getPower(StanceDancerPower.POWER_ID);
        if (dancer instanceof StanceDancerPower) {
            ((StanceDancerPower) dancer).onComboTrigger();
        }
    }
}
