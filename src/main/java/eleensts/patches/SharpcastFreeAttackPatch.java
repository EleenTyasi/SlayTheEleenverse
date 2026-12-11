package eleensts.patches;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.rooms.AbstractRoom;
import eleensts.powers.SharpcastPower;

@SpirePatch(clz = AbstractCard.class, method = "freeToPlay")
public class SharpcastFreeAttackPatch {
    @SpirePostfixPatch
    public static boolean postfix(boolean __result, AbstractCard __instance) {
        if (__result) {
            return true;
        }
        if (AbstractDungeon.player != null
                && AbstractDungeon.currMapNode != null
                && AbstractDungeon.getCurrRoom() != null
                && AbstractDungeon.getCurrRoom().phase == AbstractRoom.RoomPhase.COMBAT
                && __instance.type == AbstractCard.CardType.ATTACK
                && AbstractDungeon.player.hasPower(SharpcastPower.POWER_ID)) {
            return true;
        }
        return false;
    }
}
