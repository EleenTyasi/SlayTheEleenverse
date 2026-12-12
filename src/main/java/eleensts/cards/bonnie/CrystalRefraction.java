package eleensts.cards.bonnie;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DamageAllEnemiesAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.CardUTIL;
import eleensts.character.Bonnie;
import eleensts.powers.RepelPower;
import eleensts.util.ComboHelper;
import eleensts.util.EleenCardTags;

public class CrystalRefraction extends CardUTIL {
    public static final String ID = makeID("CrystalRefraction");

    public CrystalRefraction() {
        super(ID, 1, CardType.ATTACK, CardRarity.UNCOMMON, CardTarget.ALL_ENEMY, Bonnie.Meta.CARD_COLOR);
        setDamage(6, 3);
        setMagic(1, 1);
        setCustomVar("BD", 5, 2);
        this.isMultiDamage = true;
        this.tags.add(EleenCardTags.EARTH);
        this.tags.add(EleenCardTags.COMBO_2);
    }

    @Override
    public void applyPowers() {
        int realBase = this.baseDamage;
        if (ComboHelper.isPlayerAtStep(1)) this.baseDamage += customVar("BD");
        super.applyPowers();
        this.baseDamage = realBase;
        this.isDamageModified = this.damage != this.baseDamage;
    }

    @Override
    public void calculateCardDamage(AbstractMonster mo) {
        int realBase = this.baseDamage;
        if (ComboHelper.isPlayerAtStep(1)) this.baseDamage += customVar("BD");
        super.calculateCardDamage(mo);
        this.baseDamage = realBase;
        this.isDamageModified = this.damage != this.baseDamage;
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        boolean combo = ComboHelper.isAtStep(p, 1);
        calculateCardDamage(null);
        addToBot(new DamageAllEnemiesAction(p, multiDamage, damageTypeForTurn, AbstractGameAction.AttackEffect.SLASH_HORIZONTAL));
        if (combo) {
            addToBot(new ApplyPowerAction(p, p, new RepelPower(p, this.magicNumber), this.magicNumber));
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
