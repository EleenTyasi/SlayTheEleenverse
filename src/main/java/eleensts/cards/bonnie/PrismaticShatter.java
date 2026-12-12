package eleensts.cards.bonnie;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAllEnemiesAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.AbstractPower;
import eleensts.cards.CardUTIL;
import eleensts.character.Bonnie;
import eleensts.powers.DodgeChancePower;
import eleensts.util.EleenCardTags;

public class PrismaticShatter extends CardUTIL {
    public static final String ID = makeID("PrismaticShatter");

    public PrismaticShatter() {
        super(ID, 2, CardType.ATTACK, CardRarity.RARE, CardTarget.ALL_ENEMY, Bonnie.Meta.CARD_COLOR);
        setDamage(12, 4);
        setMagic(3, 1); // Bonus damage per 10% Dodge Chance
        this.isMultiDamage = true;
        this.tags.add(EleenCardTags.EARTH);
    }

    private int getDodgeBonus() {
        if (AbstractDungeon.player == null) return 0;
        AbstractPower dodge = AbstractDungeon.player.getPower(DodgeChancePower.POWER_ID);
        if (dodge == null || dodge.amount <= 0) return 0;
        return (dodge.amount / 10) * this.magicNumber;
    }

    @Override
    public void applyPowers() {
        int realBase = this.baseDamage;
        this.baseDamage += getDodgeBonus();
        super.applyPowers();
        this.baseDamage = realBase;
        this.isDamageModified = this.damage != this.baseDamage;
    }

    @Override
    public void calculateCardDamage(AbstractMonster mo) {
        int realBase = this.baseDamage;
        this.baseDamage += getDodgeBonus();
        super.calculateCardDamage(mo);
        this.baseDamage = realBase;
        this.isDamageModified = this.damage != this.baseDamage;
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        calculateCardDamage(null);
        addToBot(new DamageAllEnemiesAction(p, multiDamage, damageTypeForTurn, AbstractGameAction.AttackEffect.LIGHTNING));
    }
}
