package eleensts.cards.eleen;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.actions.common.LoseHPAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.CardUTIL;
import eleensts.character.Eleen;
import eleensts.util.EleenCardTags;

public class Seamrip extends CardUTIL {
    public static final String ID = makeID("Seamrip");

    public Seamrip() {
        // ID, Cost, Type, Rarity, Target, Color, Explicit Art
        super(ID, 1, CardType.ATTACK, CardRarity.UNCOMMON, CardTarget.ENEMY, Eleen.Meta.CARD_COLOR);

        // Damage: 12 base, +3 on upgrade (15)
        setDamage(12, 3);

        // HPC (HP Cost): 5 base, -2 on upgrade (3)
        // Using a custom var allows !eleensts:HPC! to highlight and update in the JSON description
        setCustomVar("HPC", 5, -2);
        this.tags.add(EleenCardTags.PHYSICAL);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        // 1. Pay the HP cost
        addToBot(new LoseHPAction(p, p, customVar("HPC")));

        // 2. Main single-target damage
        addToBot(new DamageAction(m, new DamageInfo(p, damage, damageTypeForTurn), AbstractGameAction.AttackEffect.SLASH_HEAVY));

        // 3. Splash Damage calculation (Half of current card damage)
        // Since we use 'damage' here, it includes Strength and other buffs applied to the main hit
        int splashDmg = damage / 2;

        for (AbstractMonster mo : AbstractDungeon.getMonsters().monsters) {
            if (!mo.isDeadOrEscaped() && mo != m) {
                // Thorns type damage prevents the splash from triggering "on-damage" loops unnecessarily
                addToBot(new DamageAction(mo, new DamageInfo(p, splashDmg, DamageInfo.DamageType.THORNS), AbstractGameAction.AttackEffect.SLASH_HORIZONTAL));
            }
        }
    }
}