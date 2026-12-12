package eleensts.cards.bonnie;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.WeakPower;
import eleensts.cards.CardUTIL;
import eleensts.character.Bonnie;
import eleensts.util.ComboHelper;
import eleensts.util.EleenCardTags;

public class LowSweep extends CardUTIL {
    public static final String ID = makeID("LowSweep");

    public LowSweep() {
        super(ID, 1, CardType.ATTACK, CardRarity.COMMON, CardTarget.ENEMY, Bonnie.Meta.CARD_COLOR);
        setDamage(6, 3);
        setMagic(1, 1);
        this.tags.add(EleenCardTags.PHYSICAL);
        this.tags.add(EleenCardTags.COMBO_1);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new DamageAction(m, new DamageInfo(p, damage, damageTypeForTurn), AbstractGameAction.AttackEffect.BLUNT_LIGHT));
        addToBot(new ApplyPowerAction(m, p, new WeakPower(m, this.magicNumber, false), this.magicNumber));
        ComboHelper.setStep1(p);
    }
}
