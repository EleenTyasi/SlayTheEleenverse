package eleensts.cards.bonnie;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.CardUTIL;
import eleensts.character.Bonnie;
import eleensts.powers.MirageCounterPower;

public class MirageCounter extends CardUTIL {
    public static final String ID = makeID("MirageCounter");

    public MirageCounter() {
        super(ID, 1, CardType.POWER, CardRarity.UNCOMMON, CardTarget.SELF, Bonnie.Meta.CARD_COLOR);
        setMagic(6, 3);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new ApplyPowerAction(p, p, new MirageCounterPower(p, this.magicNumber), this.magicNumber));
    }
}
