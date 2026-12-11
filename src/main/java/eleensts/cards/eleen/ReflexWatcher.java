package eleensts.cards.eleen;

import com.megacrit.cardcrawl.actions.common.MakeTempCardInHandAction;
import com.megacrit.cardcrawl.actions.utility.ScryAction;
import com.megacrit.cardcrawl.cards.tempCards.Miracle;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.AssistCard;
import eleensts.character.Eleen;

public class ReflexWatcher extends AssistCard {
    public static final String ID = makeID("ReflexWatcher");

    public ReflexWatcher() {
        super(ID, 1, CardType.SKILL, CardRarity.UNCOMMON, CardTarget.SELF, Eleen.Meta.CARD_COLOR);

        // Scry: 3 (+1 = 4)
        setMagic(3, 1);
        // Miracles added: 1 (+1 = 2)
        setCustomVar("MIR", 1, 1);
        setExhaust(true);
        this.cardsToPreview = new Miracle();
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new ScryAction(this.magicNumber));
        addToBot(new MakeTempCardInHandAction(new Miracle(), customVar("MIR")));
    }
}
