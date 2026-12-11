package eleensts.cards.eleen;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DamageAllEnemiesAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.FrailPower;
import com.megacrit.cardcrawl.powers.PoisonPower;
import com.megacrit.cardcrawl.powers.VulnerablePower;
import com.megacrit.cardcrawl.powers.WeakPower;
import eleensts.cards.CardUTIL;
import eleensts.character.Eleen;

public class BadBreath extends CardUTIL {
    public static final String ID = makeID("BadBreath");

    public BadBreath() {
        // ID, Cost, Type, Rarity, Target, Color
        super(ID, 3, CardType.ATTACK, CardRarity.RARE, CardTarget.ALL_ENEMY, Eleen.Meta.CARD_COLOR);

        setDamage(4, 1);          // 4x5 damage, +1 on upgrade
        setMagic(3, 1);           // Vulnerable, Weak, Frail amount
        setCustomVar("P", 10, 5); // Poison amount
        setExhaust(true, false);  // Base exhausts, upgrade does not

        this.isMultiDamage = true;
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        // Deal damage 5 times to all enemies
        for (int i = 0; i < 5; i++) {
            addToBot(new DamageAllEnemiesAction(p, multiDamage, damageTypeForTurn, AbstractGameAction.AttackEffect.POISON));
        }

        // Apply debuffs to all enemies
        for (AbstractMonster mo : AbstractDungeon.getCurrRoom().monsters.monsters) {
            if (!mo.isDeadOrEscaped()) {
                addToBot(new ApplyPowerAction(mo, p, new VulnerablePower(mo, magicNumber, false), magicNumber));
                addToBot(new ApplyPowerAction(mo, p, new WeakPower(mo, magicNumber, false), magicNumber));
                addToBot(new ApplyPowerAction(mo, p, new FrailPower(mo, magicNumber, false), magicNumber));
                addToBot(new ApplyPowerAction(mo, p, new PoisonPower(mo, p, customVar("P")), customVar("P")));
            }
        }
    }
}