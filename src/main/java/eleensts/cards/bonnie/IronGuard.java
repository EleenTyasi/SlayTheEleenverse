package eleensts.cards.bonnie;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.CardUTIL;
import eleensts.character.Bonnie;
import eleensts.powers.DodgeChancePower;
import eleensts.powers.RepelPower;

public class IronGuard extends CardUTIL {
    public static final String ID = makeID("IronGuard");

    public IronGuard() {
        super(ID, 1, CardType.SKILL, CardRarity.COMMON, CardTarget.SELF, Bonnie.Meta.CARD_COLOR);
        setMagic(1, 1);
        setCustomVar("DC", 10, 5);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new ApplyPowerAction(p, p, new RepelPower(p, this.magicNumber), this.magicNumber));
        addToBot(new ApplyPowerAction(p, p, new DodgeChancePower(p, customVar("DC")), customVar("DC")));
    }
}
