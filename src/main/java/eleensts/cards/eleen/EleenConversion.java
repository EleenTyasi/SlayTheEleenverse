package eleensts.cards.eleen;

import com.megacrit.cardcrawl.actions.common.GainEnergyAction;
import com.megacrit.cardcrawl.actions.common.LoseHPAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.CardUTIL;
import eleensts.character.Eleen;

public class EleenConversion extends CardUTIL {
    public static final String ID = makeID("Conversion");

    public EleenConversion() {
        // ID, Cost, Type, Rarity, Target, Color, Explicit Art
        super(ID, 0, CardType.SKILL, CardRarity.RARE, CardTarget.SELF, Eleen.Meta.CARD_COLOR, "EleenConversion.png");

        // magicNumber: % of Max HP to lose. 25% base, -10% on upgrade (15%)
        setMagic(25, -10);
    }

    @Override
    public boolean canUse(AbstractPlayer p, AbstractMonster m) {
        boolean canUse = super.canUse(p, m);
        if (!canUse) return false;

        // Calculate the amount of HP that will be lost based on MAX HP
        int hpLoss = (int) (p.maxHealth * (this.magicNumber / 100.0f));

        // Suicide prevention: Check current health against the cost calculated from max health
        if (p.currentHealth <= hpLoss) {
            this.cantUseMessage = cardStrings.EXTENDED_DESCRIPTION[0];
            return false;
        }

        return true;
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        // 1. Calculate HP loss based on MAX HP
        int hpLoss = (int) (p.maxHealth * (this.magicNumber / 100.0f));

        // Safety floor: Ensure at least 1 HP is lost if calculation results in 0
        if (hpLoss < 1) hpLoss = 1;

        // 2. Apply the loss (LoseHPAction ignores block and is non-lethal by engine standard,
        // but our canUse check prevents using it if it would kill)
        addToBot(new LoseHPAction(p, p, hpLoss));

        // 3. Gain the energy (Gain 3 Energy)
        addToBot(new GainEnergyAction(3));
    }
}