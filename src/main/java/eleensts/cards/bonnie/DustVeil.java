package eleensts.cards.bonnie;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.CardUTIL;
import eleensts.character.Bonnie;
import eleensts.powers.DustVeilPower;

public class DustVeil extends CardUTIL {
    public static final String ID = makeID("DustVeil");

    public DustVeil() {
        super(ID, 1, CardType.POWER, CardRarity.UNCOMMON, CardTarget.SELF, Bonnie.Meta.CARD_COLOR);
        setMagic(1);
        setInnate(false, true);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new ApplyPowerAction(p, p, new DustVeilPower(p, this.magicNumber), this.magicNumber));
    }
}
