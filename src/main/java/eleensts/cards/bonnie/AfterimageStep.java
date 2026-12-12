package eleensts.cards.bonnie;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.CardUTIL;
import eleensts.character.Bonnie;
import eleensts.powers.AfterimageStepPower;

public class AfterimageStep extends CardUTIL {
    public static final String ID = makeID("AfterimageStep");

    public AfterimageStep() {
        super(ID, 1, CardType.POWER, CardRarity.RARE, CardTarget.SELF, Bonnie.Meta.CARD_COLOR);
        setMagic(6, 4);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new ApplyPowerAction(p, p, new AfterimageStepPower(p, this.magicNumber), this.magicNumber));
    }
}
