package eleensts.cards.eleen;

import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.actions.common.LoseHPAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.CardUTIL;
import eleensts.character.Eleen;

public class Bloodweave extends CardUTIL {
    public static final String ID = makeID("Bloodweave");

    public Bloodweave() {
        super(ID, 1, CardType.SKILL, CardRarity.COMMON, CardTarget.SELF, Eleen.Meta.CARD_COLOR);

        // Block: 9 (+3 = 12)
        setBlock(9, 3);
        // HP Cost: 2
        setMagic(2);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new LoseHPAction(p, p, this.magicNumber));
        addToBot(new GainBlockAction(p, p, this.block));
        addToBot(new DrawCardAction(p, 1));
    }
}
