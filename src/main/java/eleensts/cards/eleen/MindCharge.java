package eleensts.cards.eleen;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DiscardAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.CardUTIL;
import eleensts.character.Eleen;
import eleensts.powers.MindChargePower;

public class MindCharge extends CardUTIL {
    public static final String ID = makeID("MindCharge");

    public MindCharge() {
        super(ID, 1, CardType.SKILL, CardRarity.UNCOMMON, CardTarget.SELF, Eleen.Meta.CARD_COLOR);

        // Multiplier: 2x (+1 = 3x on upgrade)
        setMagic(2, 1);
        // Random cards discarded: 2 (-1 = 1 on upgrade)
        setCustomVar("DISC", 2, -1);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new DiscardAction(p, p, customVar("DISC"), true));
        addToBot(new ApplyPowerAction(p, p, new MindChargePower(p, this.magicNumber), this.magicNumber));
    }
}
