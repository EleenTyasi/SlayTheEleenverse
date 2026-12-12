package eleensts.cards.bonnie;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.CardUTIL;
import eleensts.character.Bonnie;
import eleensts.util.ComboHelper;
import eleensts.util.EleenCardTags;

public class CrossPunch extends CardUTIL {
    public static final String ID = makeID("CrossPunch");

    public CrossPunch() {
        super(ID, 1, CardType.ATTACK, CardRarity.COMMON, CardTarget.ENEMY, Bonnie.Meta.CARD_COLOR);
        setDamage(7, 3);
        setMagic(5, 2);
        this.tags.add(EleenCardTags.PHYSICAL);
        this.tags.add(EleenCardTags.COMBO_2);
    }

    @Override
    public void applyPowers() {
        int realBase = this.baseDamage;
        if (ComboHelper.isPlayerAtStep(1)) this.baseDamage += this.magicNumber;
        super.applyPowers();
        this.baseDamage = realBase;
        this.isDamageModified = this.damage != this.baseDamage;
    }

    @Override
    public void calculateCardDamage(AbstractMonster mo) {
        int realBase = this.baseDamage;
        if (ComboHelper.isPlayerAtStep(1)) this.baseDamage += this.magicNumber;
        super.calculateCardDamage(mo);
        this.baseDamage = realBase;
        this.isDamageModified = this.damage != this.baseDamage;
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        boolean combo = ComboHelper.isAtStep(p, 1);
        calculateCardDamage(m);
        addToBot(new DamageAction(m, new DamageInfo(p, damage, damageTypeForTurn), AbstractGameAction.AttackEffect.BLUNT_HEAVY));
        if (combo) {
            addToBot(new DrawCardAction(p, 1));
            ComboHelper.advanceToStep2(p);
        }
    }

    @Override
    public void triggerOnGlowCheck() {
        this.glowColor = ComboHelper.isPlayerAtStep(1)
                ? AbstractCard.GOLD_BORDER_GLOW_COLOR.cpy()
                : AbstractCard.BLUE_BORDER_GLOW_COLOR.cpy();
    }
}
