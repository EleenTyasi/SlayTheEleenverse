package eleensts.cards.eleen;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.CardUTIL;
import eleensts.character.Eleen;

public class Bufudyne extends CardUTIL {
    public static final String ID = makeID("Bufudyne");

    public Bufudyne() {
        // Passing stats directly to CardUTIL: ID, Cost, Type, Rarity, Target, Color
        super(ID, 2, CardType.ATTACK, CardRarity.RARE, CardTarget.ENEMY, Eleen.Meta.CARD_COLOR);

        setDamage(7);
        setBlock(5);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new GainBlockAction(p, p, block));
        addToBot(new DamageAction(m, new DamageInfo(p, damage, damageTypeForTurn), AbstractGameAction.AttackEffect.BLUNT_HEAVY));
    }

    @Override
    public void applyPowers() {
        int count = getBufuCount();
        int bD = baseDamage;
        int bB = baseBlock;

        this.baseDamage = count * bD;
        this.baseBlock = count * bB;
        super.applyPowers();

        this.baseDamage = bD;
        this.baseBlock = bB;
        this.isDamageModified = damage != baseDamage;
        this.isBlockModified = block != baseBlock;
    }

    @Override
    public void calculateCardDamage(AbstractMonster mo) {
        int count = getBufuCount();
        int bD = baseDamage;
        int bB = baseBlock;

        this.baseDamage = count * bD;
        this.baseBlock = count * bB;
        super.calculateCardDamage(mo);

        this.baseDamage = bD;
        this.baseBlock = bB;
        this.isDamageModified = damage != baseDamage;
        this.isBlockModified = block != baseBlock;
    }

    private int getBufuCount() {
        int count = 0;
        for (AbstractCard c : AbstractDungeon.player.masterDeck.group) {
            if (c.cardID.equals(makeID("Bufu"))) {
                count++;
            }
        }
        return count;
    }
}