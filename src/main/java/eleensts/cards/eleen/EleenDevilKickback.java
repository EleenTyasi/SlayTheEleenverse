package eleensts.cards.eleen;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.LoseHPAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.ThornsPower;
import eleensts.cards.CardUTIL;
import eleensts.character.Eleen;

public class EleenDevilKickback extends CardUTIL {
    public static final String ID = makeID("DevilKickback");

    public EleenDevilKickback() {
        // ID, Cost, Type, Rarity, Target, Color, Explicit Art
        super(ID, 1, CardType.SKILL, CardRarity.UNCOMMON, CardTarget.SELF, Eleen.Meta.CARD_COLOR, "EleenDevilKickback.png");

        // magicNumber: HP Cost (10 base, -5 on upgrade = 5)
        setMagic(10, -5);

        // Custom variable 'TH': Thorns amount (3 base)
        setCustomVar("TH", 3);
    }

    @Override
    public boolean canUse(AbstractPlayer p, AbstractMonster m) {
        boolean canUse = super.canUse(p, m);
        if (!canUse) return false;

        // Suicide prevention: logic remains the same, checking against current magicNumber
        if (p.currentHealth <= this.magicNumber) {
            this.cantUseMessage = cardStrings.EXTENDED_DESCRIPTION[0];
            return false;
        }

        return true;
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        // Pay the blood price
        addToBot(new LoseHPAction(p, p, this.magicNumber));

        // Gain the Thorns
        int thornsAmt = customVar("TH");
        addToBot(new ApplyPowerAction(p, p, new ThornsPower(p, thornsAmt), thornsAmt));
    }
}