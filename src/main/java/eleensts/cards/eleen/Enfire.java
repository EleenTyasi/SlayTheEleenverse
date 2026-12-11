package eleensts.cards.eleen;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.CardUTIL;
import eleensts.character.Eleen;
import eleensts.powers.EnfirePower;

public class Enfire extends CardUTIL {
    public static final String ID = makeID("Enfire");

    public Enfire() {
        super(ID, 1, CardType.POWER, CardRarity.UNCOMMON, CardTarget.SELF, Eleen.Meta.CARD_COLOR);

        // Bonus Strike damage: 3 (+1 = 4)
        setMagic(3, 1);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new ApplyPowerAction(p, p, new EnfirePower(p, this.magicNumber), this.magicNumber));
    }
}
