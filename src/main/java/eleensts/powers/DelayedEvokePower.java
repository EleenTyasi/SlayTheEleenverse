package eleensts.powers;

import basemod.interfaces.CloneablePowerInterface;
import com.megacrit.cardcrawl.actions.defect.EvokeOrbAction;
import com.megacrit.cardcrawl.actions.common.RemoveSpecificPowerAction;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.localization.PowerStrings;
import com.megacrit.cardcrawl.powers.AbstractPower;
import eleensts.BasicMod;

public class DelayedEvokePower extends AbstractPower implements CloneablePowerInterface {
    public static final String POWER_ID = BasicMod.makeID("DelayedEvokePower");
    private static final PowerStrings powerStrings = CardCrawlGame.languagePack.getPowerStrings(POWER_ID);
    public static final String NAME = powerStrings.NAME;
    public static final String[] DESCRIPTIONS = powerStrings.DESCRIPTIONS;

    private final int initialAmount;
    private final boolean recurring;

    public DelayedEvokePower(AbstractCreature owner, int amount, boolean recurring) {
        this.name = NAME;
        this.ID = POWER_ID;
        this.owner = owner;
        this.amount = this.initialAmount = amount;
        this.recurring = recurring;
        this.type = PowerType.BUFF;
        this.isTurnBased = true;

        this.loadRegion("loop");
        updateDescription();
    }

    @Override
    public void atStartOfTurn() {
        if (this.amount <= 1) {
            this.flash();
            addToBot(new EvokeOrbAction(1));

            if (recurring) {
                this.amount = initialAmount;
                updateDescription();
            } else {
                addToBot(new RemoveSpecificPowerAction(this.owner, this.owner, this));
            }
        } else {
            this.reducePower(1);
        }
    }

    @Override
    public void updateDescription() {
        // You might want to update your PowerStrings to reflect "every" vs "in"
        this.description = DESCRIPTIONS[0] + this.amount + DESCRIPTIONS[1];
    }

    @Override
    public AbstractPower makeCopy() {
        return new DelayedEvokePower(owner, amount, recurring);
    }
}