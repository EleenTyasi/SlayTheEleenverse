package eleensts.cards.bonnie;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.CardUTIL;
import eleensts.character.Bonnie;
import eleensts.powers.FlowStatePower;

public class FlowState extends CardUTIL {
    public static final String ID = makeID("FlowState");

    public FlowState() {
        super(ID, 2, CardType.POWER, CardRarity.RARE, CardTarget.SELF, Bonnie.Meta.CARD_COLOR);
        setCostUpgrade(1);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new ApplyPowerAction(p, p, new FlowStatePower(p, 1), 1));
    }
}
