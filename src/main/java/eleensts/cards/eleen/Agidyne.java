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

public class Agidyne extends CardUTIL {
    public static final String ID = makeID("Agidyne");

    public Agidyne() {
        // Pass stats directly to CardUTIL: ID, Cost, Type, Rarity, Target, Color
        super(ID, 2, CardType.ATTACK, CardRarity.RARE, CardTarget.ENEMY, Eleen.Meta.CARD_COLOR);
        setDamage(8); // Damage per Agi card
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new DamageAction(m, new DamageInfo(p, damage, damageTypeForTurn), AbstractGameAction.AttackEffect.FIRE));
    }

    @Override
    public void applyPowers() {
        int count = getAgiCount();
        int origBase = this.baseDamage;
        this.baseDamage = count * origBase;
        super.applyPowers();
        this.baseDamage = origBase;
        this.isDamageModified = this.damage != this.baseDamage;
    }

    @Override
    public void calculateCardDamage(AbstractMonster mo) {
        int count = getAgiCount();
        int origBase = this.baseDamage;
        this.baseDamage = count * origBase;
        super.calculateCardDamage(mo);
        this.baseDamage = origBase;
        this.isDamageModified = this.damage != this.baseDamage;
    }

    private int getAgiCount() {
        int count = 0;
        for (AbstractCard c : AbstractDungeon.player.masterDeck.group) {
            if (c.cardID.equals(makeID("Agi"))) count++;
        }
        return count;
    }
}
