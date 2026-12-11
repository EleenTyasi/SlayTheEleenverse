package eleensts.cards.eleen;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAllEnemiesAction;
import com.megacrit.cardcrawl.actions.common.LoseHPAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.CardUTIL;
import eleensts.character.Eleen;

public class Zettaflare extends CardUTIL {
    public static final String ID = makeID("Zettaflare");

    public Zettaflare() {
        super(ID, 3, CardType.ATTACK, CardRarity.RARE, CardTarget.ALL_ENEMY, Eleen.Meta.CARD_COLOR);

        // Multiplier per card in deck: 3 (+1 = 4 on upgrade)
        setMagic(3, 1);
        setDamage(0);
        this.isMultiDamage = true;
    }

    private int computePerEnemyBaseDamage() {
        int deckSize = (AbstractDungeon.player != null && AbstractDungeon.player.masterDeck != null)
                ? AbstractDungeon.player.masterDeck.size()
                : 0;
        int totalDamage = deckSize * this.magicNumber;

        int livingEnemies = 0;
        if (AbstractDungeon.getCurrRoom() != null && AbstractDungeon.getCurrRoom().monsters != null) {
            for (AbstractMonster mo : AbstractDungeon.getCurrRoom().monsters.monsters) {
                if (!mo.isDeadOrEscaped()) {
                    livingEnemies++;
                }
            }
        }
        if (livingEnemies <= 1) {
            return totalDamage;
        }
        // Distribute evenly, rounded UP
        return (totalDamage + livingEnemies - 1) / livingEnemies;
    }

    @Override
    public void applyPowers() {
        this.baseDamage = computePerEnemyBaseDamage();
        super.applyPowers();
        this.isDamageModified = this.damage != this.baseDamage;
    }

    @Override
    public void calculateCardDamage(AbstractMonster mo) {
        this.baseDamage = computePerEnemyBaseDamage();
        super.calculateCardDamage(mo);
        this.isDamageModified = this.damage != this.baseDamage;
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        int hpCost = (int) Math.ceil(p.currentHealth * 0.5f);
        if (hpCost > 0) {
            addToBot(new LoseHPAction(p, p, hpCost));
        }

        calculateCardDamage(null);
        addToBot(new DamageAllEnemiesAction(p, this.multiDamage, this.damageTypeForTurn, AbstractGameAction.AttackEffect.FIRE));
    }
}
