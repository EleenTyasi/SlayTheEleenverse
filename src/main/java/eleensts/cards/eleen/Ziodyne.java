package eleensts.cards.eleen;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.AttackDamageRandomEnemyAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.CardUTIL;
import eleensts.character.Eleen;

public class Ziodyne extends CardUTIL {
    public static final String ID = makeID("Ziodyne");

    public Ziodyne() {
        // ID, Cost, Type, Rarity, Target, Color, Explicit Art
        super(ID, 2, CardType.ATTACK, CardRarity.RARE, CardTarget.ALL_ENEMY, Eleen.Meta.CARD_COLOR);

        // Base damage: 6 (multiplied by Zio count)
        setDamage(6);

        // magicNumber: Number of random hits (4 base, +1 on upgrade = 5)
        setMagic(4, 1);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        // Standard multi-hit random targeting
        for (int i = 0; i < magicNumber; i++) {
            addToBot(new AttackDamageRandomEnemyAction(this, AbstractGameAction.AttackEffect.LIGHTNING));
        }
    }

    @Override
    public void applyPowers() {
        int count = getZioCount();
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
        int count = getZioCount();
        int bD = baseDamage;

        this.baseDamage = count * bD;
        super.calculateCardDamage(mo);

        this.baseDamage = bD;
        this.isDamageModified = (damage != baseDamage);
    }

    /**
     * Counts the number of Zio cards in the player's master deck.
     */
    private int getZioCount() {
        int count = 0;
        if (AbstractDungeon.player != null && AbstractDungeon.player.masterDeck != null) {
            String zioID = makeID("Zio");
            for (AbstractCard c : AbstractDungeon.player.masterDeck.group) {
                if (c.cardID.equals(zioID)) {
                    count++;
                }
            }
        }
        return count;
    }
}