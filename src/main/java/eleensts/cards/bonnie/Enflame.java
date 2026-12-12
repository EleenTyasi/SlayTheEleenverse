package eleensts.cards.bonnie;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.AbstractPower;
import eleensts.cards.CardUTIL;
import eleensts.character.Bonnie;
import eleensts.powers.BurnPower;

public class Enflame extends CardUTIL {
    public static final String ID = makeID("Enflame");

    public Enflame() {
        super(ID, 1, CardType.SKILL, CardRarity.UNCOMMON, CardTarget.ENEMY, Bonnie.Meta.CARD_COLOR);
        setExhaust(true);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        if (m != null) {
            AbstractPower burn = m.getPower(BurnPower.POWER_ID);
            if (burn != null && burn.amount > 0) {
                int extra = upgraded ? burn.amount * 2 : burn.amount;
                addToBot(new ApplyPowerAction(m, p, new BurnPower(m, p, extra), extra));
            }
        }
    }
}
