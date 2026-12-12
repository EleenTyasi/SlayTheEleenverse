package eleensts.cards.bonnie;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.AbstractPower;
import eleensts.cards.CardUTIL;
import eleensts.character.Bonnie;
import eleensts.powers.BurnPower;
import eleensts.powers.RaspPower;
import eleensts.util.EleenCardTags;

public class TremorSlam extends CardUTIL {
    public static final String ID = makeID("TremorSlam");

    public TremorSlam() {
        super(ID, 2, CardType.ATTACK, CardRarity.UNCOMMON, CardTarget.ENEMY, Bonnie.Meta.CARD_COLOR);
        setDamage(12, 4);
        this.tags.add(EleenCardTags.PHYSICAL);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new DamageAction(m, new DamageInfo(p, damage, damageTypeForTurn), AbstractGameAction.AttackEffect.SMASH));

        if (m != null) {
            AbstractPower burn = m.getPower(BurnPower.POWER_ID);
            if (burn instanceof BurnPower) {
                ((BurnPower) burn).triggerBurn();
            }
            AbstractPower rasp = m.getPower(RaspPower.POWER_ID);
            if (rasp instanceof RaspPower) {
                ((RaspPower) rasp).triggerRasp();
            }
        }
    }
}
