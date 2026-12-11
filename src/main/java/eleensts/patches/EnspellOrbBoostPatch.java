package eleensts.patches;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.orbs.AbstractOrb;
import com.megacrit.cardcrawl.orbs.Frost;
import com.megacrit.cardcrawl.orbs.Lightning;
import com.megacrit.cardcrawl.powers.AbstractPower;
import eleensts.powers.EnblizzardPower;
import eleensts.powers.EnthunderPower;

@SpirePatch(clz = AbstractOrb.class, method = "applyFocus")
public class EnspellOrbBoostPatch {
    @SpirePostfixPatch
    public static void postfix(AbstractOrb __instance) {
        if (AbstractDungeon.player == null) {
            return;
        }
        if (__instance instanceof Lightning) {
            AbstractPower enthunder = AbstractDungeon.player.getPower(EnthunderPower.POWER_ID);
            if (enthunder != null && enthunder.amount > 0) {
                __instance.passiveAmount = Math.max(0, __instance.passiveAmount + enthunder.amount);
                __instance.evokeAmount = Math.max(0, __instance.evokeAmount + enthunder.amount);
            }
        } else if (__instance instanceof Frost) {
            AbstractPower enblizzard = AbstractDungeon.player.getPower(EnblizzardPower.POWER_ID);
            if (enblizzard != null && enblizzard.amount > 0) {
                __instance.passiveAmount = Math.max(0, __instance.passiveAmount + enblizzard.amount);
                __instance.evokeAmount = Math.max(0, __instance.evokeAmount + enblizzard.amount);
            }
        }
    }
}
