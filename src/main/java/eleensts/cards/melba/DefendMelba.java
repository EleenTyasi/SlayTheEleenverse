package eleensts.cards.melba;

import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.CardUTIL;
import eleensts.character.Melba;

public class DefendMelba extends CardUTIL {
    public static final String ID = makeID("DefendMelba");

    public DefendMelba() {
        super(ID, 1, CardType.SKILL, CardRarity.BASIC, CardTarget.SELF, Melba.Meta.CARD_COLOR);
        setBlock(5, 3);
        this.tags.add(CardTags.STARTER_DEFEND);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new GainBlockAction(p, p, block));
    }
}
