package eleensts.cards.eleen;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DiscardAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.CardUTIL;
import eleensts.character.Eleen;
import eleensts.powers.ConcentratePower;

public class Concentrate extends CardUTIL {
    public static final String ID = makeID("Concentrate");

    public Concentrate() {
        // ID, Cost, Type, Rarity, Target, Color
        super(ID, 1, CardType.POWER, CardRarity.RARE, CardTarget.SELF, Eleen.Meta.CARD_COLOR);

        // magicNumber: 1 extra copy (2 total), +1 on upgrade (3 total)
        setMagic(1, 1);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        // Cost: Discard Hand
        int count = p.hand.size();
        addToBot(new DiscardAction(p, p, count, true));

        // Benefit: Apply Power
        addToBot(new ApplyPowerAction(p, p, new ConcentratePower(p, magicNumber), magicNumber));
    }
}