package eleensts.cards.eleen;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.CardUTIL;
import eleensts.character.Eleen;
import eleensts.powers.DiaPower;

public class DiaBraves extends CardUTIL {
    public static final String ID = makeID("DiaBraves");

    public DiaBraves() {
        super(ID, 1, CardType.SKILL, CardRarity.COMMON, CardTarget.ENEMY, Eleen.Meta.CARD_COLOR);

        // Dia: 5 (+2 = 7)
        setMagic(5, 2);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new ApplyPowerAction(m, p, new DiaPower(m, p, this.magicNumber), this.magicNumber));
    }
}
