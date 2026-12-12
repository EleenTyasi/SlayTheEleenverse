package eleensts.cards.bonnie;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.AbstractPower;
import eleensts.cards.CardUTIL;
import eleensts.character.Bonnie;
import eleensts.powers.DodgeChancePower;
import eleensts.powers.RepelPower;

public class Phantasm extends CardUTIL {
    public static final String ID = makeID("Phantasm");

    public Phantasm() {
        super(ID, 1, CardType.SKILL, CardRarity.RARE, CardTarget.SELF, Bonnie.Meta.CARD_COLOR);
        setMagic(2, 1);
        setExhaust(true);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        AbstractPower dodge = p.getPower(DodgeChancePower.POWER_ID);
        if (dodge != null && dodge.amount > 0) {
            int add = Math.min(dodge.amount, DodgeChancePower.MAX_DODGE - dodge.amount);
            if (add > 0) {
                addToBot(new ApplyPowerAction(p, p, new DodgeChancePower(p, add), add));
            }
        }
        addToBot(new ApplyPowerAction(p, p, new RepelPower(p, this.magicNumber), this.magicNumber));
    }
}
