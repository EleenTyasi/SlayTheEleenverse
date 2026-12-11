package eleensts.cards.eleen;

import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.CardUTIL;
import eleensts.character.Eleen;

public class HammerDraw extends CardUTIL {
    public static final String ID = makeID("HammerDraw");

    public HammerDraw() {
        // ID, Cost, Type, Rarity, Target, Color
        super(ID, 2, CardType.SKILL, CardRarity.BASIC, CardTarget.SELF, Eleen.Meta.CARD_COLOR);

        // magicNumber: Draw amount (2)
        setMagic(2);

        // Logic: Base exhausts, Upgrade REMOVES exhaust.
        setExhaust(true, false);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        // Draw cards based on magicNumber
        addToBot(new DrawCardAction(p, magicNumber));
    }
}
