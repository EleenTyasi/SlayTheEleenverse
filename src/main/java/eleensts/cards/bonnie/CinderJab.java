package eleensts.cards.bonnie;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.CardUTIL;
import eleensts.character.Bonnie;
import eleensts.powers.BurnPower;
import eleensts.util.EleenCardTags;

public class CinderJab extends CardUTIL {
    public static final String ID = makeID("CinderJab");

    public CinderJab() {
        super(ID, 0, CardType.ATTACK, CardRarity.COMMON, CardTarget.ENEMY, Bonnie.Meta.CARD_COLOR);
        setDamage(4, 2);
        setMagic(2, 1);
        this.tags.add(EleenCardTags.PHYSICAL);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new DamageAction(m, new DamageInfo(p, damage, damageTypeForTurn), AbstractGameAction.AttackEffect.BLUNT_LIGHT));
        addToBot(new ApplyPowerAction(m, p, new BurnPower(m, p, this.magicNumber), this.magicNumber));
    }
}
