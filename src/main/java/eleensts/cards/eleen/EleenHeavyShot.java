package eleensts.cards.eleen;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.CardUTIL;
import eleensts.character.Eleen;
import eleensts.util.EleenCardTags;
import eleensts.powers.HawksEyePower;
import eleensts.powers.SharpcastPower;

public class EleenHeavyShot extends CardUTIL {
    public static final String ID = makeID("HeavyShot");

    public EleenHeavyShot() {
        // ID, Cost, Type, Rarity, Target, Color, Explicit Art
        super(ID, 1, CardType.ATTACK, CardRarity.COMMON, CardTarget.ENEMY, Eleen.Meta.CARD_COLOR, "EleenHeavyShot.png");

        // Damage: 9 base, +3 on upgrade (12)
        setDamage(9, 3);

        // magicNumber (Proc Chance): 20% base, +25% on upgrade (45%)
        setMagic(20, 25);
        this.tags.add(EleenCardTags.PHYSICAL);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        // Deal the arrow damage
        addToBot(new DamageAction(m, new DamageInfo(p, damage, damageTypeForTurn), AbstractGameAction.AttackEffect.BLUNT_HEAVY));

        // Guaranteed Hawk's Eye if Sharpcast is active or the last card played was a Strike; otherwise roll the proc chance
        if (p.hasPower(SharpcastPower.POWER_ID) || isStrikeLastPlayed(true) || AbstractDungeon.cardRandomRng.random(0, 99) < magicNumber) {
            addToBot(new ApplyPowerAction(p, p, new HawksEyePower(p, 2), 2));
        }
    }

    @Override
    public void triggerOnGlowCheck() {
        if ((AbstractDungeon.player != null && AbstractDungeon.player.hasPower(SharpcastPower.POWER_ID)) || isStrikeLastPlayed(false)) {
            this.glowColor = AbstractCard.GOLD_BORDER_GLOW_COLOR.cpy();
        } else {
            this.glowColor = AbstractCard.BLUE_BORDER_GLOW_COLOR.cpy();
        }
    }

    private boolean isStrikeLastPlayed(boolean isInUse) {
        int size = AbstractDungeon.actionManager.cardsPlayedThisTurn.size();
        int targetIndex = isInUse ? size - 2 : size - 1;

        if (targetIndex >= 0) {
            AbstractCard lastCard = AbstractDungeon.actionManager.cardsPlayedThisTurn.get(targetIndex);
            return lastCard.hasTag(CardTags.STRIKE);
        }

        return false;
    }
}
