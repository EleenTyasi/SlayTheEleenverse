package eleensts.cards.eleen;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.CardUTIL;
import eleensts.character.Eleen;

public class Freidyne extends CardUTIL {
    public static final String ID = makeID("Freidyne");

    public Freidyne() {
        // ID, Cost, Type, Rarity, Target, Color, Explicit Art
        super(ID, 2, CardType.ATTACK, CardRarity.RARE, CardTarget.ENEMY, Eleen.Meta.CARD_COLOR);

        // Base damage: 3 per Attack card in the master deck
        setDamage(3);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new DamageAction(m, new DamageInfo(p, damage, damageTypeForTurn), AbstractGameAction.AttackEffect.SMASH));
    }

    @Override
    public void applyPowers() {
        int count = getAttackCount();
        int bD = baseDamage;

        // Temporarily boost baseDamage by the multiplier for calculation
        this.baseDamage = count * bD;
        super.applyPowers();

        // Restore original baseDamage so it doesn't permanently balloon
        this.baseDamage = bD;
        this.isDamageModified = (damage != baseDamage);
    }

    @Override
    public void calculateCardDamage(AbstractMonster mo) {
        int count = getAttackCount();
        int bD = baseDamage;

        this.baseDamage = count * bD;
        super.calculateCardDamage(mo);

        this.baseDamage = bD;
        this.isDamageModified = (damage != baseDamage);
    }

    /**
     * Counts the number of Attack cards in the player's master deck.
     */
    private int getAttackCount() {
        int count = 0;
        if (AbstractDungeon.player != null && AbstractDungeon.player.masterDeck != null) {
            for (AbstractCard c : AbstractDungeon.player.masterDeck.group) {
                if (c.type == CardType.ATTACK) {
                    count++;
                }
            }
        }
        return count;
    }
}