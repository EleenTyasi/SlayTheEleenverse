package eleensts.cards.eleen;

import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.AssistCard;
import eleensts.character.Eleen;

public class SilentStep extends AssistCard {
    public static final String ID = makeID("SilentStep");

    public SilentStep() {
        super(ID, 1, CardType.SKILL, CardRarity.COMMON, CardTarget.SELF, Eleen.Meta.CARD_COLOR);

        // Block: 5 (+3 = 8)
        setBlock(5, 3);
        // Draw: 2
        setMagic(2);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new GainBlockAction(p, p, this.block));
        addToBot(new DrawCardAction(p, this.magicNumber));
    }
}
