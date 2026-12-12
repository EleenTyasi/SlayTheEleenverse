package eleensts.cards.bonnie;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.CardUTIL;
import eleensts.character.Bonnie;
import eleensts.powers.RefractorPower;

public class Refractor extends CardUTIL {
    public static final String ID = makeID("Refractor");

    public Refractor() {
        super(ID, 1, CardType.POWER, CardRarity.RARE, CardTarget.SELF, Bonnie.Meta.CARD_COLOR);
        setCostUpgrade(0);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new ApplyPowerAction(p, p, new RefractorPower(p)));
    }
}
