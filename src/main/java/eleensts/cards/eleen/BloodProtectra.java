package eleensts.cards.eleen;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.LoseHPAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.CardUTIL;
import eleensts.character.Eleen;
import eleensts.powers.BloodProtectraPower;

public class BloodProtectra extends CardUTIL {
    public static final String ID = makeID("Protect");

    public BloodProtectra() {
        // ID, Cost, Type, Rarity, Target, Color, Optional Explicit Art
        super(ID, 1, CardType.POWER, CardRarity.RARE, CardTarget.SELF, Eleen.Meta.CARD_COLOR, "BloodProtectra.png");

        setMagic(3, 1);             // Duration 3, +1 on upgrade
        setCustomVar("HPC", 5, -2); // HP Cost 5, -2 on upgrade (3)
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new LoseHPAction(p, p, customVar("HPC")));
        addToBot(new ApplyPowerAction(p, p, new BloodProtectraPower(p, magicNumber), magicNumber));
    }
}