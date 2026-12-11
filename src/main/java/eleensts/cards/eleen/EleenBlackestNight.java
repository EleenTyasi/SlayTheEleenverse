package eleensts.cards.eleen;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.CardUTIL;
import eleensts.character.Eleen;
import eleensts.powers.BlackestNightPower;

public class EleenBlackestNight extends CardUTIL {
    public static final String ID = makeID("TBlackNight");

    public EleenBlackestNight() {
        // ID, Cost, Type, Rarity, Target, Color, Explicit Art
        super(ID, 1, CardType.SKILL, CardRarity.UNCOMMON, CardTarget.SELF, Eleen.Meta.CARD_COLOR, "EleenBlackestNight.png");

        // magicNumber: Block percentage (25% base, +5% on upgrade = 30%)
        setMagic(25, 5);

        // Custom variable 'T': Duration (3 turns base, +2 on upgrade = 5)
        setCustomVar("T", 3, 2);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        // Calculate block: (Max HP * Percentage) / 100
        // magicNumber scales automatically when upgraded
        int blockAmt = (int) (p.maxHealth * (this.magicNumber / 100.0f));

        addToBot(new GainBlockAction(p, p, blockAmt));

        // Apply the custom power for the duration
        int duration = customVar("T");
        addToBot(new ApplyPowerAction(p, p, new BlackestNightPower(p, duration), duration));
    }
}