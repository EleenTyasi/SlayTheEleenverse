package eleensts.cards.eleen;

import com.badlogic.gdx.graphics.Color;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.CardUTIL;
import eleensts.character.Eleen;
import eleensts.util.EleenCardTags;
import eleensts.powers.HawksEyePower;

public class EleenRefulgentArrow extends CardUTIL {
    public static final String ID = makeID("RefulgentArrow");

    public EleenRefulgentArrow() {
        // ID, Cost, Type, Rarity, Target, Color, Explicit Art
        super(ID, 1, CardType.ATTACK, CardRarity.COMMON, CardTarget.ENEMY, Eleen.Meta.CARD_COLOR);

        // Damage: 16 base, +4 on upgrade (20)
        setDamage(16, 4);
        this.tags.add(EleenCardTags.PHYSICAL);
    }

    @Override
    public boolean canUse(AbstractPlayer p, AbstractMonster m) {
        boolean canUse = super.canUse(p, m);
        if (!canUse) return false;

        // Condition: Player must have Hawk's Eye to cast Refulgent Arrow
        if (!p.hasPower(HawksEyePower.POWER_ID)) {
            this.cantUseMessage = cardStrings.EXTENDED_DESCRIPTION[0];
            return false;
        }
        return true;
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        // Deal high arrow damage
        addToBot(new DamageAction(m, new DamageInfo(p, damage, damageTypeForTurn), AbstractGameAction.AttackEffect.SLASH_HORIZONTAL));

        // Upgraded version provides utility: Draw 2 cards
        if (upgraded) {
            addToBot(new DrawCardAction(p, 2));
        }
    }

    @Override
    public void triggerOnGlowCheck() {
        // Visual feedback logic
        if (AbstractDungeon.player.hasPower(HawksEyePower.POWER_ID)) {
            this.glowColor = GOLD_BORDER_GLOW_COLOR.cpy();
        } else {
            this.glowColor = Color.RED.cpy();
        }
    }
}