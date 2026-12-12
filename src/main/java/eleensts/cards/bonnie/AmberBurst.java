package eleensts.cards.bonnie;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAllEnemiesAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.CardUTIL;
import eleensts.character.Bonnie;
import eleensts.powers.BlinkPower;
import eleensts.powers.RepelPower;
import eleensts.util.EleenCardTags;

public class AmberBurst extends CardUTIL {
    public static final String ID = makeID("AmberBurst");

    public AmberBurst() {
        super(ID, 1, CardType.ATTACK, CardRarity.UNCOMMON, CardTarget.ALL_ENEMY, Bonnie.Meta.CARD_COLOR);
        setDamage(6, 3);
        setMagic(4, 2);
        this.isMultiDamage = true;
        this.tags.add(EleenCardTags.EARTH);
    }

    private boolean isEmpowered() {
        return AbstractDungeon.player != null
                && (AbstractDungeon.player.hasPower(RepelPower.POWER_ID)
                || AbstractDungeon.player.hasPower(BlinkPower.POWER_ID));
    }

    @Override
    public void applyPowers() {
        int realBase = this.baseDamage;
        if (isEmpowered()) {
            this.baseDamage += this.magicNumber;
        }
        super.applyPowers();
        this.baseDamage = realBase;
        this.isDamageModified = this.damage != this.baseDamage;
    }

    @Override
    public void calculateCardDamage(AbstractMonster mo) {
        int realBase = this.baseDamage;
        if (isEmpowered()) {
            this.baseDamage += this.magicNumber;
        }
        super.calculateCardDamage(mo);
        this.baseDamage = realBase;
        this.isDamageModified = this.damage != this.baseDamage;
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        calculateCardDamage(null);
        addToBot(new DamageAllEnemiesAction(p, multiDamage, damageTypeForTurn, AbstractGameAction.AttackEffect.FIRE));
    }

    @Override
    public void triggerOnGlowCheck() {
        this.glowColor = isEmpowered()
                ? AbstractCard.GOLD_BORDER_GLOW_COLOR.cpy()
                : AbstractCard.BLUE_BORDER_GLOW_COLOR.cpy();
    }
}
