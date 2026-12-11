package eleensts.cards.eleen;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.actions.common.LoseHPAction;
import com.megacrit.cardcrawl.actions.common.RemoveSpecificPowerAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.AbstractPower;
import eleensts.cards.CardUTIL;
import eleensts.character.Eleen;

public class EleenBurnOut extends CardUTIL {
    public static final String ID = makeID("BurnOut");

    public EleenBurnOut() {
        // ID, Cost, Type, Rarity, Target, Color, Explicit Art
        super(ID, 1, CardType.ATTACK, CardRarity.UNCOMMON, CardTarget.ENEMY, Eleen.Meta.CARD_COLOR, "EleenBurnOut.png");

        setDamage(20, 8); // High damage: 20 base, +8 on upgrade (28)
        setMagic(5, -2);  // HP Cost: 5 base, -2 on upgrade (3)
    }

    @Override
    public boolean canUse(AbstractPlayer p, AbstractMonster m) {
        boolean canUse = super.canUse(p, m);
        if (!canUse) return false;

        // Requirement 1: Must have at least one buff to "Burn Out"
        boolean hasBuffs = p.powers.stream().anyMatch(pow -> pow.type == AbstractPower.PowerType.BUFF);

        if (!hasBuffs) {
            this.cantUseMessage = cardStrings.EXTENDED_DESCRIPTION[0];
            return false;
        }

        // Requirement 2: Suicide prevention
        if (p.currentHealth <= this.magicNumber) {
            this.cantUseMessage = cardStrings.EXTENDED_DESCRIPTION[1];
            return false;
        }

        return true;
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        // 1. Remove all buffs (The thematic "Burnout")
        for (AbstractPower pow : p.powers) {
            if (pow.type == AbstractPower.PowerType.BUFF) {
                addToBot(new RemoveSpecificPowerAction(p, p, pow.ID));
            }
        }

        // 2. Pay the HP cost
        addToBot(new LoseHPAction(p, p, this.magicNumber));

        // 3. Deal High Damage
        addToBot(new DamageAction(m, new DamageInfo(p, damage, damageTypeForTurn), AbstractGameAction.AttackEffect.FIRE));
    }
}