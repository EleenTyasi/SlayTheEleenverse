package eleensts.cards.bonnie;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.CardUTIL;
import eleensts.character.Bonnie;
import eleensts.powers.RaspPower;
import eleensts.util.ComboHelper;
import eleensts.util.EleenCardTags;

public class GravelToss extends CardUTIL {
    public static final String ID = makeID("GravelToss");

    public GravelToss() {
        super(ID, 1, CardType.ATTACK, CardRarity.COMMON, CardTarget.ENEMY, Bonnie.Meta.CARD_COLOR);
        setDamage(6, 3);
        setMagic(2, 1);
        this.tags.add(EleenCardTags.EARTH);
        this.tags.add(EleenCardTags.COMBO_1);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new DamageAction(m, new DamageInfo(p, damage, damageTypeForTurn), AbstractGameAction.AttackEffect.BLUNT_LIGHT));
        addToBot(new ApplyPowerAction(m, p, new RaspPower(m, p, this.magicNumber), this.magicNumber));
        ComboHelper.setStep1(p);
    }
}
