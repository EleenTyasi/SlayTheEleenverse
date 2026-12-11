package eleensts.powers;

import basemod.interfaces.CloneablePowerInterface;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.actions.utility.UseCardAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.localization.PowerStrings;
import com.megacrit.cardcrawl.powers.AbstractPower;
import eleensts.BasicMod;
import eleensts.util.EleenCardTags;
import eleensts.util.EnspellHelper;

public class EnblizzardPower extends AbstractPower implements CloneablePowerInterface {
    public static final String POWER_ID = BasicMod.makeID("EnblizzardPower");
    private static final PowerStrings powerStrings = CardCrawlGame.languagePack.getPowerStrings(POWER_ID);
    public static final String NAME = powerStrings.NAME;
    public static final String[] DESCRIPTIONS = powerStrings.DESCRIPTIONS;

    public EnblizzardPower(AbstractCreature owner, int amount) {
        this.name = NAME;
        this.ID = POWER_ID;
        this.owner = owner;
        this.amount = amount;
        this.type = PowerType.BUFF;

        this.loadRegion("blur");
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
        if (EleenCardTags.isPhysicalAttack(card)) {
            this.flash();
            addToBot(new GainBlockAction(this.owner, this.owner, this.amount));
        }
    }

    @Override
    public void updateDescription() {
        this.description = DESCRIPTIONS[0] + this.amount + DESCRIPTIONS[1] + this.amount + DESCRIPTIONS[2] + this.amount + DESCRIPTIONS[3];
    }

    @Override
    public AbstractPower makeCopy() {
        return new EnblizzardPower(owner, amount);
    }
}
