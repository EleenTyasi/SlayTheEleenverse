package eleensts.cards.bonnie;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.CardUTIL;
import eleensts.character.Bonnie;
import eleensts.powers.RaspPower;
import eleensts.util.ComboHelper;
import eleensts.util.EleenCardTags;

public class TectonicUppercut extends CardUTIL {
    public static final String ID = makeID("TectonicUppercut");

    public TectonicUppercut() {
        super(ID, 1, CardType.ATTACK, CardRarity.UNCOMMON, CardTarget.ENEMY, Bonnie.Meta.CARD_COLOR);
        setDamage(9, 3);
        setMagic(4, 2);
        setCustomVar("BD", 10, 4);
        this.tags.add(EleenCardTags.EARTH);
        this.tags.add(EleenCardTags.COMBO_3);
    }

    @Override
    public void applyPowers() {
        int realBase = this.baseDamage;
        if (ComboHelper.isPlayerAtStep(2)) this.baseDamage += customVar("BD");
        super.applyPowers();
        this.baseDamage = realBase;
        this.isDamageModified = this.damage != this.baseDamage;
    }

    @Override
    public void calculateCardDamage(AbstractMonster mo) {
        int realBase = this.baseDamage;
        if (ComboHelper.isPlayerAtStep(2)) this.baseDamage += customVar("BD");
        super.calculateCardDamage(mo);
        this.baseDamage = realBase;
        this.isDamageModified = this.damage != this.baseDamage;
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        boolean combo = ComboHelper.isAtStep(p, 2);
        calculateCardDamage(m);
        addToBot(new DamageAction(m, new DamageInfo(p, damage, damageTypeForTurn), AbstractGameAction.AttackEffect.BLUNT_HEAVY));
        if (combo) {
            addToBot(new ApplyPowerAction(m, p, new RaspPower(m, p, this.magicNumber), this.magicNumber));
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
