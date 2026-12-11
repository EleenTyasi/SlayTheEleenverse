package eleensts.cards.eleen;

import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.CardUTIL;
import eleensts.character.Eleen;

public class DefendEleen extends CardUTIL {
    public static final String ID = makeID("DefendEleen");

    public DefendEleen() {
        // We pass the stats and the explicit art string directly to the consolidated CardUTIL constructor
        super(ID, 1, CardType.SKILL, CardRarity.BASIC, CardTarget.SELF, Eleen.Meta.CARD_COLOR);

        setBlock(5, 2); // Base block 5, upgrade +2 (Total 7)
        tags.add(CardTags.STARTER_DEFEND);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new GainBlockAction(p, p, block));
    }
}