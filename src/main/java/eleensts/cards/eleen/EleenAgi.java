package eleensts.cards.eleen;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.actions.common.HealAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.CardUTIL;
import eleensts.character.Eleen;
import eleensts.powers.AstralFirePower;

public class EleenAgi extends CardUTIL {
    public static final String ID = makeID("Agi");

    public EleenAgi() {
        // ID, Cost, Type, Rarity, Target, Color, Explicit Art
        super(ID, 1, CardType.ATTACK, CardRarity.COMMON, CardTarget.ENEMY, Eleen.Meta.CARD_COLOR, "EleenAgi.png");

        // Base 8 damage, +3 on upgrade (Total 11)
        setDamage(8, 3);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        if (upgraded) {
            // Use custom action to handle the overkill math when upgraded
            addToBot(new AgiAction(m, new DamageInfo(p, damage, damageTypeForTurn)));
        } else {
            // Standard fire damage for the base version
            addToBot(new DamageAction(m, new DamageInfo(p, damage, damageTypeForTurn), AbstractGameAction.AttackEffect.FIRE));
        }

        // Grant Astral Fire to enable Fire IV combos
        addToBot(new ApplyPowerAction(p, p, new AstralFirePower(p)));
    }

    // Custom Action for Overkill Healing
    private static class AgiAction extends AbstractGameAction {
        private final DamageInfo info;

        public AgiAction(AbstractCreature target, DamageInfo info) {
            this.target = target;
            this.info = info;
            this.actionType = ActionType.DAMAGE;
            this.attackEffect = AttackEffect.FIRE;
        }

        @Override
        public void update() {
            if (target != null) {
                // Calculate total effective HP (Health + Block)
                int enemyHealth = target.currentHealth + target.currentBlock;
                int dmg = info.output;

                target.damage(info);

                // Overkill Check: If fatal and not a minion, heal the player for the difference
                if ((target.isDying || target.currentHealth <= 0) && !target.halfDead && !target.hasPower("Minion")) {
                    int overkill = dmg - enemyHealth;
                    if (overkill > 0) {
                        addToTop(new HealAction(AbstractDungeon.player, AbstractDungeon.player, overkill));
                    }
                }
            }
            this.isDone = true;
        }
    }
}