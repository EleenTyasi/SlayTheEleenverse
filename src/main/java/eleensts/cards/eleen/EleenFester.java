package eleensts.cards.eleen;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.AbstractPower;
import eleensts.cards.CardUTIL;
import eleensts.character.Eleen;

public class EleenFester extends CardUTIL {
    public static final String ID = makeID("EleenFester");

    public EleenFester() {
        super(ID, 1, CardType.ATTACK, CardRarity.UNCOMMON, CardTarget.ENEMY, Eleen.Meta.CARD_COLOR);

        // Base damage: 8 (+3 = 11)
        setDamage(8, 3);
        // Bonus damage per debuff: 6 (+2 = 8)
        setMagic(6, 2);
    }

    private int countDebuffs(AbstractMonster m) {
        if (m == null) {
            return 0;
        }
        int count = 0;
        for (AbstractPower power : m.powers) {
            if (power.type == AbstractPower.PowerType.DEBUFF) {
                count++;
            }
        }
        return count;
    }

    @Override
    public void calculateCardDamage(AbstractMonster mo) {
        int realBaseDamage = this.baseDamage;
        this.baseDamage += countDebuffs(mo) * this.magicNumber;
        super.calculateCardDamage(mo);
        this.baseDamage = realBaseDamage;
        this.isDamageModified = this.damage != this.baseDamage;
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        calculateCardDamage(m);
        addToBot(new DamageAction(m, new DamageInfo(p, this.damage, this.damageTypeForTurn), AbstractGameAction.AttackEffect.POISON));
    }

    @Override
    public void triggerOnGlowCheck() {
        boolean anyDebuffed = false;
        if (AbstractDungeon.getCurrRoom() != null && AbstractDungeon.getCurrRoom().monsters != null) {
            for (AbstractMonster m : AbstractDungeon.getCurrRoom().monsters.monsters) {
                if (!m.isDeadOrEscaped() && countDebuffs(m) > 0) {
                    anyDebuffed = true;
                    break;
                }
            }
        }
        this.glowColor = anyDebuffed
                ? AbstractCard.GOLD_BORDER_GLOW_COLOR.cpy()
                : AbstractCard.BLUE_BORDER_GLOW_COLOR.cpy();
    }
}
