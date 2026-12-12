package eleensts.cards.bonnie;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DamageAllEnemiesAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.CardUTIL;
import eleensts.character.Bonnie;
import eleensts.powers.RepelPower;
import eleensts.util.ComboHelper;
import eleensts.util.EleenCardTags;

public class CrystalNova extends CardUTIL {
    public static final String ID = makeID("CrystalNova");

    public CrystalNova() {
        super(ID, 2, CardType.ATTACK, CardRarity.RARE, CardTarget.ALL_ENEMY, Bonnie.Meta.CARD_COLOR);
        setDamage(14, 4);
        setMagic(2);
        this.isMultiDamage = true;
        this.tags.add(EleenCardTags.EARTH);
        this.tags.add(EleenCardTags.COMBO_3);
    }

    @Override
    public void applyPowers() {
        int realBase = this.baseDamage;
        if (ComboHelper.isPlayerAtStep(2)) this.baseDamage *= 2;
        super.applyPowers();
        this.baseDamage = realBase;
        this.isDamageModified = this.damage != this.baseDamage;
    }

    @Override
    public void calculateCardDamage(AbstractMonster mo) {
        int realBase = this.baseDamage;
        if (ComboHelper.isPlayerAtStep(2)) this.baseDamage *= 2;
        super.calculateCardDamage(mo);
        this.baseDamage = realBase;
        this.isDamageModified = this.damage != this.baseDamage;
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        boolean combo = ComboHelper.isAtStep(p, 2);
        calculateCardDamage(null);
        DamageInfo.DamageType dmgType = combo ? DamageInfo.DamageType.HP_LOSS : this.damageTypeForTurn;
        addToBot(new DamageAllEnemiesAction(p, multiDamage, dmgType, AbstractGameAction.AttackEffect.LIGHTNING));
        if (combo) {
            addToBot(new ApplyPowerAction(p, p, new RepelPower(p, this.magicNumber), this.magicNumber));
            ComboHelper.finishCombo(p);
        }
    }

    @Override
    public void triggerOnGlowCheck() {
        this.glowColor = ComboHelper.isPlayerAtStep(2)
                ? AbstractCard.GOLD_BORDER_GLOW_COLOR.cpy()
                : AbstractCard.BLUE_BORDER_GLOW_COLOR.cpy();
    }
}
