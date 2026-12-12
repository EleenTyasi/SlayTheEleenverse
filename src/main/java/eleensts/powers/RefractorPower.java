package eleensts.powers;

import basemod.interfaces.CloneablePowerInterface;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.localization.PowerStrings;
import com.megacrit.cardcrawl.powers.AbstractPower;
import com.megacrit.cardcrawl.powers.FrailPower;
import com.megacrit.cardcrawl.powers.PoisonPower;
import com.megacrit.cardcrawl.powers.StrengthPower;
import com.megacrit.cardcrawl.powers.VulnerablePower;
import com.megacrit.cardcrawl.powers.WeakPower;
import eleensts.BasicMod;

/**
 * Whenever the owner deals Attack damage to an enemy, copies all debuffs on the owner onto that enemy.
 */
public class RefractorPower extends AbstractPower implements CloneablePowerInterface {
    public static final String POWER_ID = BasicMod.makeID("RefractorPower");
    private static final PowerStrings powerStrings = CardCrawlGame.languagePack.getPowerStrings(POWER_ID);
    public static final String NAME = powerStrings.NAME;
    public static final String[] DESCRIPTIONS = powerStrings.DESCRIPTIONS;

    public RefractorPower(AbstractCreature owner) {
        this.name = NAME;
        this.ID = POWER_ID;
        this.owner = owner;
        this.amount = -1;
        this.type = PowerType.BUFF;

        this.loadRegion("sadistic");
        updateDescription();
    }

    @Override
    public void onAttack(DamageInfo info, int damageAmount, AbstractCreature target) {
        if (info == null || info.type != DamageInfo.DamageType.NORMAL || target == null || target == this.owner || damageAmount <= 0) {
            return;
        }

        boolean appliedAny = false;
        for (AbstractPower p : this.owner.powers) {
            if (p.type != PowerType.DEBUFF) {
                continue;
            }
            AbstractPower copy = copyDebuffForTarget(p, target, this.owner);
            if (copy != null) {
                addToBot(new ApplyPowerAction(target, this.owner, copy, copy.amount));
                appliedAny = true;
            }
        }
        if (appliedAny) {
            this.flash();
        }
    }

    private AbstractPower copyDebuffForTarget(AbstractPower debuff, AbstractCreature target, AbstractCreature source) {
        int amt = debuff.amount;
        if (WeakPower.POWER_ID.equals(debuff.ID)) {
            return new WeakPower(target, amt, false);
        }
        if (VulnerablePower.POWER_ID.equals(debuff.ID)) {
            return new VulnerablePower(target, amt, false);
        }
        if (FrailPower.POWER_ID.equals(debuff.ID)) {
            return new FrailPower(target, amt, false);
        }
        if (PoisonPower.POWER_ID.equals(debuff.ID)) {
            return new PoisonPower(target, source, amt);
        }
        if (StrengthPower.POWER_ID.equals(debuff.ID) && amt < 0) {
            return new StrengthPower(target, amt);
        }
        if (BurnPower.POWER_ID.equals(debuff.ID)) {
            return new BurnPower(target, source, amt);
        }
        if (RaspPower.POWER_ID.equals(debuff.ID)) {
            return new RaspPower(target, source, amt);
        }
        if (DiaPower.POWER_ID.equals(debuff.ID)) {
            return new DiaPower(target, source, amt);
        }
        if (debuff instanceof CloneablePowerInterface) {
            AbstractPower cloned = ((CloneablePowerInterface) debuff).makeCopy();
            cloned.owner = target;
            cloned.updateDescription();
            return cloned;
        }
        return null;
    }

    @Override
    public void updateDescription() {
        this.description = DESCRIPTIONS[0];
    }

    @Override
    public AbstractPower makeCopy() {
        return new RefractorPower(owner);
    }
}
