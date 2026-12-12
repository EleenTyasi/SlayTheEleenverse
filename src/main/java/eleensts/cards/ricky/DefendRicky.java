package eleensts.cards.ricky;

import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.CardUTIL;
import eleensts.character.Ricky;

public class DefendRicky extends CardUTIL {
    public static final String ID = makeID("DefendRicky");

    public DefendRicky() {
        super(ID, 1, CardType.SKILL, CardRarity.BASIC, CardTarget.SELF, Ricky.Meta.CARD_COLOR);
        setBlock(5, 3);
        this.tags.add(CardTags.STARTER_DEFEND);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new GainBlockAction(p, p, block));
    }
}
