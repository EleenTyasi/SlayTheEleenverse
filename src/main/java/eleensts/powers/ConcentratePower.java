package eleensts.powers;

import basemod.interfaces.CloneablePowerInterface;
import com.megacrit.cardcrawl.actions.common.RemoveSpecificPowerAction;
import com.megacrit.cardcrawl.actions.utility.UseCardAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.CardQueueItem;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.PowerStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.AbstractPower;
import eleensts.BasicMod;

public class ConcentratePower extends AbstractPower implements CloneablePowerInterface {
    public static final String POWER_ID = BasicMod.makeID("ConcentratePower");
    private static final PowerStrings powerStrings = CardCrawlGame.languagePack.getPowerStrings(POWER_ID);
    public static final String NAME = powerStrings.NAME;
    public static final String[] DESCRIPTIONS = powerStrings.DESCRIPTIONS;

    private boolean activeNextTurn;

    public ConcentratePower(AbstractCreature owner, int amount) {
        this.name = NAME;
        this.ID = POWER_ID;
        this.owner = owner;
        this.amount = amount;
        this.type = PowerType.BUFF;
        this.activeNextTurn = false; // Starts inactive, waits for next turn

        this.loadRegion("doubleTap");

        updateDescription();
    }

    @Override
    public void atStartOfTurn() {
        this.activeNextTurn = true;
        updateDescription();
        flash();
    }

    @Override
    public void onUseCard(AbstractCard card, UseCardAction action) {
        // Only trigger if it is the "Next Turn" and the card is an Attack
        if (!activeNextTurn || card.type != AbstractCard.CardType.ATTACK || card.purgeOnUse) {
            return;
        }

        this.flash();
        AbstractMonster m = null;
        if (action.target != null) {
            m = (AbstractMonster) action.target;
        }

        // Create the copies
        for (int i = 0; i < this.amount; i++) {
            AbstractCard tmp = card.makeSameInstanceOf();
            AbstractDungeon.player.limbo.addToBottom(tmp);
            tmp.current_x = card.current_x;
            tmp.current_y = card.current_y;
            tmp.target_x = (float) Settings.WIDTH / 2.0F - 300.0F * Settings.scale;
            tmp.target_y = (float) Settings.HEIGHT / 2.0F;

            if (m != null) {
                tmp.calculateCardDamage(m);
            }

            tmp.purgeOnUse = true;
            AbstractDungeon.actionManager.addCardQueueItem(new CardQueueItem(tmp, m, card.energyOnUse, true, true), true);
        }

        // Remove the power after triggering
        addToBot(new RemoveSpecificPowerAction(this.owner, this.owner, this));
    }

    @Override
    public void updateDescription() {
        int times = amount + 1;
        if (activeNextTurn) {
            description = DESCRIPTIONS[1] + times + DESCRIPTIONS[2];
        } else {
            description = DESCRIPTIONS[0] + times + DESCRIPTIONS[2];
        }
    }

    @Override
    public AbstractPower makeCopy() {
        return new ConcentratePower(owner, amount);
    }
}