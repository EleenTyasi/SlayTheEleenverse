package eleensts.powers;

import basemod.interfaces.CloneablePowerInterface;
import com.megacrit.cardcrawl.actions.common.ReducePowerAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.PowerStrings;
import com.megacrit.cardcrawl.powers.AbstractPower;
import com.megacrit.cardcrawl.vfx.combat.BlockedWordEffect;
import eleensts.BasicMod;

/**
 * Gives a percentage chance (capped at 75%) to completely avoid incoming Attack damage.
 * On a successful dodge, halves current Dodge Chance.
 */
public class DodgeChancePower extends AbstractPower implements CloneablePowerInterface {
    public static final String POWER_ID = BasicMod.makeID("DodgeChancePower");
    public static final int MAX_DODGE = 75;

    private static final PowerStrings powerStrings = CardCrawlGame.languagePack.getPowerStrings(POWER_ID);
    public static final String NAME = powerStrings.NAME;
    public static final String[] DESCRIPTIONS = powerStrings.DESCRIPTIONS;

    public DodgeChancePower(AbstractCreature owner, int amount) {
        this.name = NAME;
        this.ID = POWER_ID;
        this.owner = owner;
        this.amount = Math.min(MAX_DODGE, amount);
        this.type = PowerType.BUFF;
        this.priority = 1; // Check Dodge before Repel

        this.loadRegion("afterImage");
        updateDescription();
    }

    @Override
    public void stackPower(int stackAmount) {
        this.fontScale = 8.0F;
        this.amount = Math.min(MAX_DODGE, this.amount + stackAmount);
        updateDescription();
    }

    @Override
    public int onAttackedToChangeDamage(DamageInfo info, int damageAmount) {
        if (damageAmount > 0 && info.type == DamageInfo.DamageType.NORMAL && info.owner != this.owner) {
            if (AbstractDungeon.cardRandomRng.random(0, 99) < this.amount) {
                this.flash();
                AbstractDungeon.effectList.add(new BlockedWordEffect(
                        this.owner, this.owner.hb.cX, this.owner.hb.cY, "DODGED!"));
                int loss = Math.max(1, this.amount / 2);
                addToTop(new ReducePowerAction(this.owner, this.owner, this, loss));

                AbstractPower counter = this.owner.getPower(MirageCounterPower.POWER_ID);
                if (counter instanceof MirageCounterPower && info.owner != null) {
                    ((MirageCounterPower) counter).triggerCounter(info.owner);
                }
                return 0;
            }
        }
        return damageAmount;
    }

    @Override
    public void updateDescription() {
        this.description = DESCRIPTIONS[0] + this.amount + DESCRIPTIONS[1] + MAX_DODGE + DESCRIPTIONS[2];
    }

    @Override
    public AbstractPower makeCopy() {
        return new DodgeChancePower(owner, amount);
    }
}
