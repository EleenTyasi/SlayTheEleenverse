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

public class DoubleTap extends CardUTIL {
    public static final String ID = makeID("DoubleTap");

    public DoubleTap() {
        // ID, Cost, Type, Rarity, Target, Color, Optional Explicit Art
        super(ID, 2, CardType.ATTACK, CardRarity.COMMON, CardTarget.ENEMY, Eleen.Meta.CARD_COLOR, "DoubleTap.png");

        // Base 9 damage, +3 on upgrade (Total 12)
        setDamage(9, 3);
        // Hawk's Eye proc chance: 25% base, +20% on upgrade (45%)
        setMagic(25, 20);
        this.tags.add(EleenCardTags.PHYSICAL);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        // Standard double-hit logic
        addToBot(new DamageAction(m, new DamageInfo(p, damage, damageTypeForTurn), AbstractGameAction.AttackEffect.SLASH_DIAGONAL));
        addToBot(new DamageAction(m, new DamageInfo(p, damage, damageTypeForTurn), AbstractGameAction.AttackEffect.SLASH_DIAGONAL));

        // Chance to grant Hawk's Eye (guaranteed by Sharpcast)
        if (p.hasPower(SharpcastPower.POWER_ID) || AbstractDungeon.cardRandomRng.random(0, 99) < magicNumber) {
            addToBot(new ApplyPowerAction(p, p, new HawksEyePower(p, 2), 2));
        }
    }

    @Override
    public void triggerOnGlowCheck() {
        if (AbstractDungeon.player != null && AbstractDungeon.player.hasPower(SharpcastPower.POWER_ID)) {
            this.glowColor = AbstractCard.GOLD_BORDER_GLOW_COLOR.cpy();
        } else {
            this.glowColor = AbstractCard.BLUE_BORDER_GLOW_COLOR.cpy();
        }
    }
}
