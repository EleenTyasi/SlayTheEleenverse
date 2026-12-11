package eleensts.cards.eleen;

import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.actions.defect.ChannelAction;
import com.megacrit.cardcrawl.actions.defect.IncreaseMaxOrbAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.orbs.Frost;
import eleensts.cards.AssistCard;
import eleensts.character.Eleen;

public class DefectGlacier extends AssistCard {
    public static final String ID = makeID("DefectGlacier");

    public DefectGlacier() {
        super(ID, 2, CardType.SKILL, CardRarity.UNCOMMON, CardTarget.SELF, Eleen.Meta.CARD_COLOR);

        // Block: 7 (+3 = 10)
        setBlock(7, 3);
        // Frost channeled: 2
        setMagic(2);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        if (p.maxOrbs < 2) {
            addToBot(new IncreaseMaxOrbAction(2 - p.maxOrbs));
        }
        addToBot(new GainBlockAction(p, p, this.block));
        for (int i = 0; i < this.magicNumber; i++) {
            addToBot(new ChannelAction(new Frost()));
        }
    }
}
