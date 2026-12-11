package eleensts.cards.eleen;

import com.badlogic.gdx.graphics.Color;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.actions.common.RemoveSpecificPowerAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.CardUTIL;
import eleensts.character.Eleen;
import eleensts.powers.AstralFirePower;

public class EleenFireIV extends CardUTIL {
    public static final String ID = makeID("FireIV");

    public EleenFireIV() {
        // ID, Cost, Type, Rarity, Target, Color, Explicit Art
        super(ID, 1, CardType.ATTACK, CardRarity.RARE, CardTarget.ENEMY, Eleen.Meta.CARD_COLOR, "EleenFireIV.png");

        // Damage: 22 base, +8 on upgrade (30)
        setDamage(22, 8);
    }

    @Override
    public boolean canUse(AbstractPlayer p, AbstractMonster m) {
        boolean canUse = super.canUse(p, m);
        if (!canUse) return false;

        // Condition: Player must have Astral Fire to cast Fire IV
        if (!p.hasPower(AstralFirePower.POWER_ID)) {
            this.cantUseMessage = cardStrings.EXTENDED_DESCRIPTION[0];
            return false;
        }
        return true;
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        // Deal heavy fire damage
        addToBot(new DamageAction(m, new DamageInfo(p, damage, damageTypeForTurn), AbstractGameAction.AttackEffect.FIRE));

        // Consume the Astral Fire charge
        addToBot(new RemoveSpecificPowerAction(p, p, AstralFirePower.POWER_ID));
    }

    @Override
    public void triggerOnGlowCheck() {
        // Visual feedback: Gold if you have the power (ready to fire), Red if you don't (locked)
        if (AbstractDungeon.player.hasPower(AstralFirePower.POWER_ID)) {
            this.glowColor = GOLD_BORDER_GLOW_COLOR.cpy();
        } else {
            this.glowColor = Color.RED.cpy();
        }
    }
}