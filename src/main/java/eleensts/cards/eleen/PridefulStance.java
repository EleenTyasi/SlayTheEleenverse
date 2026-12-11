package eleensts.cards.eleen;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.CardUTIL;
import eleensts.character.Eleen;
import eleensts.powers.PridefulStancePower;

public class PridefulStance extends CardUTIL {
    public static final String ID = makeID("PridefulStance");

    public PridefulStance() {
        // ID, Cost, Type, Rarity, Target, Color, Explicit Art
        super(ID, 1, CardType.POWER, CardRarity.UNCOMMON, CardTarget.SELF, Eleen.Meta.CARD_COLOR, "EleenPridefulStance.png");

        // magicNumber (Multiplier): 1 base, +1 on upgrade (2)
        setMagic(1, 1);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        // Apply the Prideful Stance power with the scaled multiplier
        addToBot(new ApplyPowerAction(p, p, new PridefulStancePower(p, magicNumber), magicNumber));
    }
}