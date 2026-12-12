package eleensts.cards.bonnie;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.CardUTIL;
import eleensts.character.Bonnie;
import eleensts.powers.ShredderFangPower;

public class ShredderFang extends CardUTIL {
    public static final String ID = makeID("ShredderFang");

    public ShredderFang() {
        super(ID, 1, CardType.POWER, CardRarity.UNCOMMON, CardTarget.SELF, Bonnie.Meta.CARD_COLOR);
        setMagic(3, 2);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new ApplyPowerAction(p, p, new ShredderFangPower(p, this.magicNumber), this.magicNumber));
    }
}
