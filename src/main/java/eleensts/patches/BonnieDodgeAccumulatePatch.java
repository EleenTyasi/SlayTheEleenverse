package eleensts.patches;

import com.evacipated.cardcrawl.modthespire.lib.SpirePatch;
import com.evacipated.cardcrawl.modthespire.lib.SpirePostfixPatch;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.AbstractPower;
import eleensts.character.Bonnie;
import eleensts.powers.DodgeChancePower;

/**
 * Bonnie accumulates Dodge Chance whenever she deals unblocked Attack damage to enemies.
 */
@SpirePatch(clz = AbstractMonster.class, method = "damage")
public class BonnieDodgeAccumulatePatch {
    @SpirePostfixPatch
    public static void postfix(AbstractMonster __instance, DamageInfo info) {
        AbstractPlayer p = AbstractDungeon.player;
        if (p == null || p.chosenClass != Bonnie.Meta.BONNIE || info == null) {
            return;
        }
        if (info.owner == p && info.type == DamageInfo.DamageType.NORMAL && __instance.lastDamageTaken > 0) {
            int current = 0;
            AbstractPower existing = p.getPower(DodgeChancePower.POWER_ID);
            if (existing != null) {
                current = existing.amount;
            }
            if (current < DodgeChancePower.MAX_DODGE) {
                int gain = Math.max(2, __instance.lastDamageTaken / 2);
                int clampedGain = Math.min(gain, DodgeChancePower.MAX_DODGE - current);
                if (clampedGain > 0) {
                    AbstractDungeon.actionManager.addToBottom(
                            new ApplyPowerAction(p, p, new DodgeChancePower(p, clampedGain), clampedGain));
                }
            }
        }
    }
}
