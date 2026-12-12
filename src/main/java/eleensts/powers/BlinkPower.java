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
 * Blink: Nullifies incoming Attack hits (1 stack per hit). Checked after Dodge Chance and before Repel.
 */
public class BlinkPower extends AbstractPower implements CloneablePowerInterface {
    public static final String POWER_ID = BasicMod.makeID("BlinkPower");
    private static final PowerStrings powerStrings = CardCrawlGame.languagePack.getPowerStrings(POWER_ID);
    public static final String NAME = powerStrings.NAME;
    public static final String[] DESCRIPTIONS = powerStrings.DESCRIPTIONS;

    public BlinkPower(AbstractCreature owner, int amount) {
        this.name = NAME;
        this.ID = POWER_ID;
        this.owner = owner;
        this.amount = amount;
        this.type = PowerType.BUFF;
        this.priority = 3; // Runs after DodgeChancePower (1) and before RepelPower (5)

        this.loadRegion("buffer");
        updateDescription();
    }

    @Override
    public int onAttackedToChangeDamage(DamageInfo info, int damageAmount) {
        if (damageAmount > 0 && this.amount > 0 && info.type == DamageInfo.DamageType.NORMAL && info.owner != this.owner) {
            this.flash();
            AbstractDungeon.effectList.add(new BlockedWordEffect(
                    this.owner, this.owner.hb.cX, this.owner.hb.cY, "BLINK!"));
            addToTop(new ReducePowerAction(this.owner, this.owner, this, 1));

            AbstractPower counter = this.owner.getPower(MirageCounterPower.POWER_ID);
            if (counter instanceof MirageCounterPower && info.owner != null) {
                ((MirageCounterPower) counter).triggerCounter(info.owner);
            }
            return 0;
        }
        return damageAmount;
    }

    @Override
    public void updateDescription() {
        if (this.amount == 1) {
            this.description = DESCRIPTIONS[0];
        } else {
            this.description = DESCRIPTIONS[1] + this.amount + DESCRIPTIONS[2];
        }
    }

    @Override
    public AbstractPower makeCopy() {
        return new BlinkPower(owner, amount);
    }
}
