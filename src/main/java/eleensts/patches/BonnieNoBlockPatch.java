package eleensts.patches;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePrefixPatch;
import com.evacipated.cardcrawl.modthespire.lib.SpireReturn;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.AbstractCreature;
import eleensts.character.Bonnie;

/**
 * Bonnie cannot gain Block; she relies on Dodge Chance and Repel instead.
 */
@SpirePatch(clz = AbstractCreature.class, method = "addBlock")
public class BonnieNoBlockPatch {
    @SpirePrefixPatch
    public static SpireReturn<Void> prefix(AbstractCreature __instance, int blockAmount) {
        if (__instance instanceof AbstractPlayer
                && ((AbstractPlayer) __instance).chosenClass == Bonnie.Meta.BONNIE) {
            return SpireReturn.Return(null);
        }
        return SpireReturn.Continue();
    }
}
