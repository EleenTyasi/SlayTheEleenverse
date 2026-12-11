package eleensts.cards.eleen;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.RegenPower;
import eleensts.cards.CardUTIL;
import eleensts.character.Eleen;

public class Restitch extends CardUTIL {
    // Note: The ID refers to "Mending" to match your CardStrings.json
    public static final String ID = makeID("Mending");

    public Restitch() {
        // ID, Cost, Type, Rarity, Target, Color, Explicit Art
        super(ID, 2, CardType.SKILL, CardRarity.UNCOMMON, CardTarget.SELF, Eleen.Meta.CARD_COLOR);

        // Regen amount: 10 base, +1 on upgrade (11)
        setMagic(10, 1);

        // Base is Ethereal, Upgrade removes it
        setEthereal(true, false);

        // This card always exhausts
        setExhaust(true);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        int healAmt = magicNumber;

        // If this was the last card in hand, double the effect.
        // In Spire, the card being played is already removed from the hand
        // when use() executes, so size 0 means it was the final card.
        if (p.hand.isEmpty()) {
            healAmt *= 2;
        }

        addToBot(new ApplyPowerAction(p, p, new RegenPower(p, healAmt), healAmt));
    }
}