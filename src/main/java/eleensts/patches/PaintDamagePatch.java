package eleensts.patches;

import com.badlogic.gdx.math.MathUtils;
import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.AbstractPower;
import eleensts.powers.BlackPaintPower;
import eleensts.powers.BlackPaintStancePower;
import eleensts.powers.RadiantNextLightPower;
import eleensts.powers.WhitePaintPower;
import eleensts.powers.WhitePaintStancePower;
import eleensts.util.EleenCardTags;

import java.util.ArrayList;

public class PaintDamagePatch {

    private static int getStanceFlatBonus(AbstractPlayer p, AbstractCard card) {
        if (p == null || card == null || card.type != AbstractCard.CardType.ATTACK) {
            return 0;
        }
        int bonus = 0;
        if (card.hasTag(EleenCardTags.LIGHT)) {
            if (p.hasPower(WhitePaintStancePower.POWER_ID)) {
                bonus += WhitePaintStancePower.LIGHT_BONUS;
            }
            AbstractPower radiant = p.getPower(RadiantNextLightPower.POWER_ID);
            if (radiant != null) {
                bonus += radiant.amount;
            }
        }
        if (p.hasPower(BlackPaintStancePower.POWER_ID)) {
            if (card.hasTag(EleenCardTags.DARK) || EleenCardTags.isPhysicalAttack(card)) {
                bonus += BlackPaintStancePower.ATTACK_BONUS;
            }
        }
        return bonus;
    }

    private static boolean hasPaintVuln(AbstractCard card, AbstractMonster m) {
        if (card == null || m == null || m.isDeadOrEscaped()) {
            return false;
        }
        if (card.hasTag(EleenCardTags.LIGHT) && m.hasPower(BlackPaintPower.POWER_ID)) {
            return true;
        }
        if (card.hasTag(EleenCardTags.DARK) && m.hasPower(WhitePaintPower.POWER_ID)) {
            return true;
        }
        return false;
    }

    @SpirePatch(clz = AbstractCard.class, method = "applyPowers")
    public static class ApplyPowersPatch {
        @SpirePostfixPatch
        public static void postfix(AbstractCard __instance) {
            AbstractPlayer p = AbstractDungeon.player;
            if (p == null || __instance.type != AbstractCard.CardType.ATTACK) {
                return;
            }
            int flatBonus = getStanceFlatBonus(p, __instance);
            if (flatBonus > 0) {
                __instance.damage += flatBonus;
                if (__instance.damage != __instance.baseDamage) {
                    __instance.isDamageModified = true;
                }
                if (__instance.multiDamage != null) {
                    for (int i = 0; i < __instance.multiDamage.length; i++) {
                        __instance.multiDamage[i] += flatBonus;
                    }
                }
            }
        }
    }

    @SpirePatch(clz = AbstractCard.class, method = "calculateCardDamage", paramtypez = {AbstractMonster.class})
    public static class CalculateCardDamagePatch {
        @SpirePostfixPatch
        public static void postfix(AbstractCard __instance, AbstractMonster mo) {
            AbstractPlayer p = AbstractDungeon.player;
            if (p == null || __instance.type != AbstractCard.CardType.ATTACK) {
                return;
            }
            int flatBonus = getStanceFlatBonus(p, __instance);

            if (mo != null) {
                if (flatBonus > 0) {
                    __instance.damage += flatBonus;
                }
                if (hasPaintVuln(__instance, mo)) {
                    __instance.damage = MathUtils.floor(__instance.damage * 1.5F);
                }
                if (__instance.damage != __instance.baseDamage) {
                    __instance.isDamageModified = true;
                }
            }

            if (__instance.multiDamage != null && AbstractDungeon.getCurrRoom() != null
                    && AbstractDungeon.getCurrRoom().monsters != null) {
                ArrayList<AbstractMonster> monsters = AbstractDungeon.getCurrRoom().monsters.monsters;
                for (int i = 0; i < __instance.multiDamage.length && i < monsters.size(); i++) {
                    if (flatBonus > 0) {
                        __instance.multiDamage[i] += flatBonus;
                    }
                    if (hasPaintVuln(__instance, monsters.get(i))) {
                        __instance.multiDamage[i] = MathUtils.floor(__instance.multiDamage[i] * 1.5F);
                        __instance.isDamageModified = true;
                    }
                }
                if (__instance.multiDamage.length > 0 && mo == null) {
                    __instance.damage = __instance.multiDamage[0];
                    if (__instance.damage != __instance.baseDamage) {
                        __instance.isDamageModified = true;
                    }
                }
            }
        }
    }
}
