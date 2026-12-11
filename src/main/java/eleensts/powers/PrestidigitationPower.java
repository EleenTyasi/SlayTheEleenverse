package eleensts.powers;

import basemod.interfaces.CloneablePowerInterface;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageRandomEnemyAction;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.actions.common.ExhaustSpecificCardAction;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.actions.common.GainEnergyAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.cards.status.Burn;
import com.megacrit.cardcrawl.cards.status.Dazed;
import com.megacrit.cardcrawl.cards.status.Slimed;
import com.megacrit.cardcrawl.cards.status.VoidCard;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.PowerStrings;
import com.megacrit.cardcrawl.powers.AbstractPower;
import eleensts.BasicMod;

public class PrestidigitationPower extends AbstractPower implements CloneablePowerInterface {
    public static final String POWER_ID = BasicMod.makeID("PrestidigitationPower");
    private static final PowerStrings powerStrings = CardCrawlGame.languagePack.getPowerStrings(POWER_ID);
    public static final String NAME = powerStrings.NAME;
    public static final String[] DESCRIPTIONS = powerStrings.DESCRIPTIONS;

    public PrestidigitationPower(AbstractCreature owner, int amount) {
        this.name = NAME;
        this.ID = POWER_ID;
        this.owner = owner;
        this.amount = amount;
        this.type = PowerType.BUFF;
        this.isTurnBased = false;

        this.loadRegion("evolve");
        updateDescription();
    }

    private int getBurnDamage() {
        return 3 + 3 * this.amount; // 6 at 1, 9 at 2, ...
    }

    private int getBlockAmount() {
        return 2 + 3 * this.amount; // 5 at 1, 8 at 2, ...
    }

    private int getDazedDraw() {
        return this.amount; // 1 at 1, 2 at 2, ...
    }

    private int getSlimedEnergy() {
        return this.amount; // 1 at 1, 2 at 2, ...
    }

    private int getVoidEnergy() {
        return 1 + this.amount; // 2 at 1 (nets +1), 3 at 2 (nets +2), ...
    }

    @Override
    public void onCardDraw(AbstractCard card) {
        if (card.type != AbstractCard.CardType.STATUS) {
            return;
        }

        this.flash();
        addToBot(new ExhaustSpecificCardAction(card, AbstractDungeon.player.hand));

        if (Burn.ID.equals(card.cardID)) {
            addToBot(new DamageRandomEnemyAction(
                    new DamageInfo(this.owner, getBurnDamage(), DamageInfo.DamageType.THORNS),
                    AbstractGameAction.AttackEffect.FIRE));
        } else if (Dazed.ID.equals(card.cardID)) {
            addToBot(new DrawCardAction(this.owner, getDazedDraw()));
        } else if (Slimed.ID.equals(card.cardID)) {
            addToBot(new GainEnergyAction(getSlimedEnergy()));
        } else if (VoidCard.ID.equals(card.cardID)) {
            addToBot(new GainEnergyAction(getVoidEnergy()));
        } else {
            // Wound and any other Status cards grant Block
            addToBot(new GainBlockAction(this.owner, this.owner, getBlockAmount()));
        }
    }

    @Override
    public void updateDescription() {
        this.description = DESCRIPTIONS[0] + getBurnDamage()
                + DESCRIPTIONS[1] + getBlockAmount()
                + DESCRIPTIONS[2] + getDazedDraw()
                + DESCRIPTIONS[3] + getSlimedEnergy()
                + DESCRIPTIONS[4] + getVoidEnergy()
                + DESCRIPTIONS[5];
    }

    @Override
    public AbstractPower makeCopy() {
        return new PrestidigitationPower(owner, amount);
    }
}
