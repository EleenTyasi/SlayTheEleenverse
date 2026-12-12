package eleensts.cards.bonnie;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.AbstractPower;
import eleensts.cards.CardUTIL;
import eleensts.character.Bonnie;
import eleensts.powers.RaspPower;

public class StoneCrumble extends CardUTIL {
    public static final String ID = makeID("StoneCrumble");

    public StoneCrumble() {
        super(ID, 1, CardType.SKILL, CardRarity.UNCOMMON, CardTarget.ENEMY, Bonnie.Meta.CARD_COLOR);
        setExhaust(true);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        if (m != null) {
            AbstractPower rasp = m.getPower(RaspPower.POWER_ID);
            if (rasp != null && rasp.amount > 0) {
                int extra = upgraded ? rasp.amount * 2 : rasp.amount;
                addToBot(new ApplyPowerAction(m, p, new RaspPower(m, p, extra), extra));
            }
        }
    }
}
