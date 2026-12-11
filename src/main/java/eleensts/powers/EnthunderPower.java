package eleensts.powers;

import basemod.interfaces.CloneablePowerInterface;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.utility.UseCardAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.localization.PowerStrings;
import com.megacrit.cardcrawl.powers.AbstractPower;
import com.megacrit.cardcrawl.powers.VulnerablePower;
import eleensts.BasicMod;
import eleensts.util.EleenCardTags;
import eleensts.util.EnspellHelper;

public class EnthunderPower extends AbstractPower implements CloneablePowerInterface {
    public static final String POWER_ID = BasicMod.makeID("EnthunderPower");
    private static final PowerStrings powerStrings = CardCrawlGame.languagePack.getPowerStrings(POWER_ID);
    public static final String NAME = powerStrings.NAME;
    public static final String[] DESCRIPTIONS = powerStrings.DESCRIPTIONS;

    public EnthunderPower(AbstractCreature owner, int amount) {
        this.name = NAME;
        this.ID = POWER_ID;
        this.owner = owner;
        this.amount = amount;
        this.type = PowerType.BUFF;

        this.loadRegion("storm");
        updateDescription();
    }

    @Override
    public void onInitialApplication() {
        EnspellHelper.removeOtherEnspells(this.owner, this.ID);
        EnspellHelper.refreshPlayerOrbs();
    }

    @Override
    public void stackPower(int stackAmount) {
        super.stackPower(stackAmount);
        EnspellHelper.refreshPlayerOrbs();
    }

    @Override
    public void onRemove() {
        EnspellHelper.refreshPlayerOrbs();
    }

    @Override
    public float atDamageGive(float damage, DamageInfo.DamageType type, AbstractCard card) {
        if (EleenCardTags.isPhysicalAttack(card) && type == DamageInfo.DamageType.NORMAL) {
            return damage + this.amount;
        }
        return damage;
    }

    @Override
    public void onUseCard(AbstractCard card, UseCardAction action) {
        if (EleenCardTags.isPhysicalAttack(card) && action.target != null) {
            this.flash();
            addToBot(new ApplyPowerAction(action.target, this.owner, new VulnerablePower(action.target, 1, false), 1));
        }
    }

    @Override
    public void updateDescription() {
        this.description = DESCRIPTIONS[0] + this.amount + DESCRIPTIONS[1] + this.amount + DESCRIPTIONS[2];
    }

    @Override
    public AbstractPower makeCopy() {
        return new EnthunderPower(owner, amount);
    }
}
