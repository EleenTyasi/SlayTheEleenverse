package eleensts.cards.eleen;

import com.megacrit.cardcrawl.actions.defect.ChannelAction;
import com.megacrit.cardcrawl.actions.defect.IncreaseMaxOrbAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.orbs.Lightning;
import eleensts.cards.AssistCard;
import eleensts.character.Eleen;

public class DefectSpark extends AssistCard {
    public static final String ID = makeID("DefectSpark");

    public DefectSpark() {
        super(ID, 1, CardType.SKILL, CardRarity.COMMON, CardTarget.SELF, Eleen.Meta.CARD_COLOR);

        // Lightning channeled: 1 (+1 = 2)
        setMagic(1, 1);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        if (p.maxOrbs < 1) {
            addToBot(new IncreaseMaxOrbAction(1));
        }
        for (int i = 0; i < this.magicNumber; i++) {
            addToBot(new ChannelAction(new Lightning()));
        }
    }
}
