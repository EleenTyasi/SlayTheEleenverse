package eleensts.util;

import com.megacrit.cardcrawl.actions.common.RemoveSpecificPowerAction;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.orbs.AbstractOrb;
import eleensts.powers.EnblizzardPower;
import eleensts.powers.EnfirePower;
import eleensts.powers.EnthunderPower;
import eleensts.powers.EnwindPower;

public class EnspellHelper {
    private static final String[] ENSPELL_IDS = {
            EnfirePower.POWER_ID,
            EnblizzardPower.POWER_ID,
            EnwindPower.POWER_ID,
            EnthunderPower.POWER_ID
    };

    /**
     * Ensures only one En-spell power is active on the owner at a time.
     */
    public static void removeOtherEnspells(AbstractCreature owner, String keepPowerId) {
        if (owner == null) {
            return;
        }
        for (String id : ENSPELL_IDS) {
            if (!id.equals(keepPowerId) && owner.hasPower(id)) {
                AbstractDungeon.actionManager.addToTop(new RemoveSpecificPowerAction(owner, owner, id));
            }
        }
    }

    /**
     * Re-applies focus/orb modifiers on all current player orbs so Enthunder/Enblizzard updates immediately.
     */
    public static void refreshPlayerOrbs() {
        if (AbstractDungeon.player != null && AbstractDungeon.player.orbs != null) {
            for (AbstractOrb orb : AbstractDungeon.player.orbs) {
                orb.applyFocus();
                orb.updateDescription();
            }
        }
    }
}
