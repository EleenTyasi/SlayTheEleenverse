package eleensts.cards.eleen;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.LoseHPAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.StrengthPower;
import eleensts.cards.CardUTIL;
import eleensts.character.Eleen;
import eleensts.powers.RagingStrikesPower;

public class EleenRagingStrikes extends CardUTIL {
    public static final String ID = makeID("RagingStrikes");

    public EleenRagingStrikes() {
        // ID, Cost, Type, Rarity, Target, Color, Explicit Art
        super(ID, 1, CardType.SKILL, CardRarity.UNCOMMON, CardTarget.SELF, Eleen.Meta.CARD_COLOR, "EleenRagingStrikes.png");

        // magicNumber: Strength Gain (3 base, +1 on upgrade = 4)
        setMagic(3, 1);

        // Custom Var 'H': HP Cost (3)
        setCustomVar("H", 3);

        // Custom Var 'T': Duration (3 turns)
        setCustomVar("T", 3);

        // Base card is normal, Upgraded card is Innate
        setInnate(false, true);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        // 1. Pay the HP cost (3)
        addToBot(new LoseHPAction(p, p, customVar("H")));

        // 2. Apply the Strength (magicNumber scales on upgrade)
        addToBot(new ApplyPowerAction(p, p, new StrengthPower(p, magicNumber), magicNumber));

        // 3. Apply the Timer (removes strength after 'T' turns)
        int duration = customVar("T");
        addToBot(new ApplyPowerAction(p, p, new RagingStrikesPower(p, duration, magicNumber), duration));
    }
}