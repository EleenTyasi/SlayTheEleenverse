package eleensts.cards.eleen;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.MakeTempCardInHandAction;
import com.megacrit.cardcrawl.cards.tempCards.Shiv;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.EnvenomPower;
import eleensts.cards.AssistCard;
import eleensts.character.Eleen;

public class SilentAssist extends AssistCard {
    public static final String ID = makeID("SilentAssist");

    public SilentAssist() {
        // ID, Cost, Type, Rarity, Target, Color, Explicit Art
        super(ID, 1, CardType.SKILL, CardRarity.RARE, CardTarget.SELF, Eleen.Meta.CARD_COLOR, "EleenSilentAssist.png");

        // magicNumber: 4 Shivs, +1 on upgrade (5)
        setMagic(4, 1);

        // This card exhausts after use
        setExhaust(true);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        // Create the Shivs in hand
        addToBot(new MakeTempCardInHandAction(new Shiv(), magicNumber));

        // Upgraded version also applies a level 2 Envenom buff
        if (upgraded) {
            addToBot(new ApplyPowerAction(p, p, new EnvenomPower(p, 2), 2));
        }
    }
}