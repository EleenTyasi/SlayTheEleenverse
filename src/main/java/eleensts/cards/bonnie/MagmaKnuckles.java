package eleensts.cards.bonnie;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.CardUTIL;
import eleensts.character.Bonnie;
import eleensts.powers.MagmaKnucklesPower;

public class MagmaKnuckles extends CardUTIL {
    public static final String ID = makeID("MagmaKnuckles");

    public MagmaKnuckles() {
        super(ID, 2, CardType.POWER, CardRarity.RARE, CardTarget.SELF, Bonnie.Meta.CARD_COLOR);
        setMagic(2, 1);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new ApplyPowerAction(p, p, new MagmaKnucklesPower(p, this.magicNumber), this.magicNumber));
    }
}
