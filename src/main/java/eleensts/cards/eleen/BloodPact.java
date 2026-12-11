package eleensts.cards.eleen;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.CardUTIL;
import eleensts.character.Eleen;
import eleensts.powers.BloodPactPower;

public class BloodPact extends CardUTIL {
    public static final String ID = makeID("BloodPact");

    public BloodPact() {
        super(ID, 1, CardType.POWER, CardRarity.UNCOMMON, CardTarget.SELF, Eleen.Meta.CARD_COLOR);

        // Temporary Strength per HP loss: 1 (+1 = 2)
        setMagic(1, 1);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new ApplyPowerAction(p, p, new BloodPactPower(p, this.magicNumber), this.magicNumber));
    }
}
