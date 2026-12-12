package eleensts.patches;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.core.AbstractCreature;
import eleensts.powers.CrumblePower;

@SpirePatch(clz = AbstractCreature.class, method = "addBlock", paramtypez = {int.class})
public class CrumbleBlockPatch {
    @SpirePostfixPatch
    public static void postfix(AbstractCreature __instance, int blockAmount) {
        if (__instance != null && __instance.hasPower(CrumblePower.POWER_ID) && __instance.currentBlock > 1) {
            __instance.currentBlock = 1;
        }
    }
}
