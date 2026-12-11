package eleensts.cards.eleen;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.RemoveSpecificPowerAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.RitualPower;
import eleensts.cards.CardUTIL;
import eleensts.character.Eleen;
import eleensts.powers.BloodPactPower;

public class BloodRitual extends CardUTIL {
    public static final String ID = makeID("BloodRitual");

    public BloodRitual() {
        super(ID, 2, CardType.SKILL, CardRarity.UNCOMMON, CardTarget.SELF, Eleen.Meta.CARD_COLOR);

        setCostUpgrade(1);
        setExhaust(true);
        setEthereal(true);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        if (p.hasPower(BloodPactPower.POWER_ID)) {
            addToBot(new RemoveSpecificPowerAction(p, p, BloodPactPower.POWER_ID));
            addToBot(new ApplyPowerAction(p, p, new RitualPower(p, 4, true), 4));
        } else {
            addToBot(new ApplyPowerAction(p, p, new RitualPower(p, 2, true), 2));
        }
    }

    @Override
    public void triggerOnGlowCheck() {
        if (AbstractDungeon.player != null && AbstractDungeon.player.hasPower(BloodPactPower.POWER_ID)) {
            this.glowColor = AbstractCard.GOLD_BORDER_GLOW_COLOR.cpy();
        } else {
            this.glowColor = AbstractCard.BLUE_BORDER_GLOW_COLOR.cpy();
        }
    }
}
