package eleensts.cards.bonnie;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.CardUTIL;
import eleensts.character.Bonnie;
import eleensts.powers.BlinkPower;

public class BonnieBlink extends CardUTIL {
    public static final String ID = makeID("BonnieBlink");

    public BonnieBlink() {
        super(ID, 2, CardType.SKILL, CardRarity.RARE, CardTarget.SELF, Bonnie.Meta.CARD_COLOR);
        setMagic(5);
        setCostUpgrade(1);
        setExhaust(true);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new ApplyPowerAction(p, p, new BlinkPower(p, this.magicNumber), this.magicNumber));
    }
}
