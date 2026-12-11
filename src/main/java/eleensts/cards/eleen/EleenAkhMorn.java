package eleensts.cards.eleen;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.VulnerablePower;
import eleensts.cards.CardUTIL;
import eleensts.character.Eleen;

public class EleenAkhMorn extends CardUTIL {
    public static final String ID = makeID("AkhMorn");

    public EleenAkhMorn() {
        // ID, Cost, Type, Rarity, Target, Color, Explicit Art
        super(ID, 3, CardType.ATTACK, CardRarity.RARE, CardTarget.ENEMY, Eleen.Meta.CARD_COLOR, "EleenAkhMorn.png");

        setDamage(24, 4);      // 24 damage, +4 on upgrade (28)
        setMagic(3, 1);        // 3 Vulnerable, +1 on upgrade (4)

        // Base: Exhausts. Upgrade: Does NOT Exhaust.
        setExhaust(true, false);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        // 1. Main Damage (Heavy Slash)
        addToBot(new DamageAction(m, new DamageInfo(p, damage, damageTypeForTurn), AbstractGameAction.AttackEffect.SLASH_HEAVY));

        // 2. Splash Damage (50% of the calculated card damage)
        int splashDmg = damage / 2;

        for (AbstractMonster mo : AbstractDungeon.getMonsters().monsters) {
            if (!mo.isDeadOrEscaped() && mo != m) {
                // Using THORNS type for splash to ignore certain damage modifiers/visuals
                addToBot(new DamageAction(mo, new DamageInfo(p, splashDmg, DamageInfo.DamageType.THORNS), AbstractGameAction.AttackEffect.FIRE));
            }
        }

        // 3. Apply Vulnerable to the main target
        addToBot(new ApplyPowerAction(m, p, new VulnerablePower(m, magicNumber, false), magicNumber));
    }
}