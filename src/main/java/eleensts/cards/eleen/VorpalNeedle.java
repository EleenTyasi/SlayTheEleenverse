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
import eleensts.util.EleenCardTags;

public class VorpalNeedle extends CardUTIL {
    public static final String ID = makeID("VorpalNeedle");
    private static final int BASE_DAMAGE = 4;
    private static final int UPGRADE_BASE_DAMAGE = 2; // 6 when upgraded

    public VorpalNeedle() {
        // ID, Cost, Type, Rarity, Target, Color, Explicit Art
        super(ID, 1, CardType.ATTACK, CardRarity.COMMON, CardTarget.ENEMY, Eleen.Meta.CARD_COLOR, "EleenVorpalNeedle.png");

        // Starting damage: 4 (+2 = 6)
        setDamage(BASE_DAMAGE, UPGRADE_BASE_DAMAGE);
        // Bonus damage per previous Vorpal Needle played this combat: 3 (+2 = 5)
        setMagic(3, 2);
        this.tags.add(EleenCardTags.PHYSICAL);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        calculateCardDamage(m);
        addToBot(new DamageAction(m, new DamageInfo(p, damage, damageTypeForTurn), AbstractGameAction.AttackEffect.SLASH_HEAVY));
    }

    @Override
    public void applyPowers() {
        int realBase = getStartingBaseDamage();
        this.baseDamage = realBase + this.magicNumber * countPreviousVorpalPlays();
        super.applyPowers();
        this.baseDamage = realBase;
        this.isDamageModified = this.damage != this.baseDamage;
    }

    @Override
    public void calculateCardDamage(AbstractMonster mo) {
        int realBase = getStartingBaseDamage();
        this.baseDamage = realBase + this.magicNumber * countPreviousVorpalPlays();
        super.calculateCardDamage(mo);
        this.baseDamage = realBase;
        this.isDamageModified = this.damage != this.baseDamage;
    }

    private int getStartingBaseDamage() {
        return upgraded ? BASE_DAMAGE + UPGRADE_BASE_DAMAGE : BASE_DAMAGE;
    }

    private int countPreviousVorpalPlays() {
        int count = 0;
        if (AbstractDungeon.actionManager != null) {
            for (AbstractCard c : AbstractDungeon.actionManager.cardsPlayedThisCombat) {
                if (c.cardID.equals(ID) && c != this) {
                    count++;
                }
            }
        }
        return count;
    }
}
