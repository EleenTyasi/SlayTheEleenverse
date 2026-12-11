package eleensts.cards.eleen;

import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.actions.common.GainEnergyAction;
import com.megacrit.cardcrawl.actions.common.LoseHPAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.AssistCard;
import eleensts.character.Eleen;

public class IroncladOffering extends AssistCard {
    public static final String ID = makeID("IroncladOffering");

    public IroncladOffering() {
        super(ID, 0, CardType.SKILL, CardRarity.UNCOMMON, CardTarget.SELF, Eleen.Meta.CARD_COLOR);

        // Draw: 2 (+1 = 3)
        setMagic(2, 1);
        // HP Cost: 3 (-1 = 2)
        setCustomVar("HPC", 3, -1);
        setExhaust(true);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new LoseHPAction(p, p, customVar("HPC")));
        addToBot(new GainEnergyAction(1));
        addToBot(new DrawCardAction(p, this.magicNumber));
    }
}
