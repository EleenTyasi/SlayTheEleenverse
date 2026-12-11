package eleensts.patches;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.rooms.TreasureRoomBoss;
import eleensts.util.UnlockManager;

@SpirePatch(clz = TreasureRoomBoss.class, method = "onPlayerEntry")
public class Act1UnlockPatch {
    @SpirePostfixPatch
    public static void postfix(TreasureRoomBoss __instance) {
        if (AbstractDungeon.actNum == 1 && AbstractDungeon.player != null) {
            UnlockManager.onAct1Cleared(AbstractDungeon.player.chosenClass);
        }
    }
}
