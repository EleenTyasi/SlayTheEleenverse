package eleensts.cards.eleen;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.WeakPower;
import eleensts.cards.CardUTIL;
import eleensts.character.Eleen;

public class Garudyne extends CardUTIL {
    public static final String ID = makeID("Garudyne");

    public Garudyne() {
        super(ID, 2, CardType.ATTACK, CardRarity.RARE, CardTarget.ENEMY, Eleen.Meta.CARD_COLOR);

        // Damage per Eleen Garu in deck: 7 (+2 = 9)
        setDamage(7, 2);
        // Weak: 2 (+1 = 3)
        setMagic(2, 1);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new DamageAction(m, new DamageInfo(p, this.damage, this.damageTypeForTurn), AbstractGameAction.AttackEffect.SLASH_HEAVY));
        addToBot(new ApplyPowerAction(m, p, new WeakPower(m, this.magicNumber, false), this.magicNumber));
    }

    @Override
    public void applyPowers() {
        int count = getGaruCount();
        int origBase = this.baseDamage;
        this.baseDamage = count * origBase;
        super.applyPowers();
        this.baseDamage = origBase;
        this.isDamageModified = this.damage != this.baseDamage;
    }

    @Override
    public void calculateCardDamage(AbstractMonster mo) {
        int count = getGaruCount();
        int origBase = this.baseDamage;
        this.baseDamage = count * origBase;
        super.calculateCardDamage(mo);
        this.baseDamage = origBase;
        this.isDamageModified = this.damage != this.baseDamage;
    }

    private int getGaruCount() {
        int count = 0;
        if (AbstractDungeon.player != null && AbstractDungeon.player.masterDeck != null) {
            for (AbstractCard c : AbstractDungeon.player.masterDeck.group) {
                if (c.cardID.equals(EleenGaru.ID)) {
                    count++;
                }
            }
        }
        return count;
    }
}
