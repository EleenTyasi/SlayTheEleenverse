package eleensts.util;

import com.evacipated.cardcrawl.modthespire.lib.SpireConfig;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import eleensts.BasicMod;
import eleensts.character.Bonnie;
import eleensts.character.Eleen;
import eleensts.character.Ricky;

import java.io.IOException;
import java.util.Properties;

/**
 * Tracks sequential Act 1 character unlocks:
 * Eleen (default) -> Bonnie -> Ricky -> Melba.
 */
public class UnlockManager {
    public static final String CHAR_ELEEN = "eleen";
    public static final String CHAR_BONNIE = "bonnie";
    public static final String CHAR_RICKY = "ricky";
    public static final String CHAR_MELBA = "melba";

    private static final String KEY_BONNIE = "bonnie_unlocked";
    private static final String KEY_RICKY = "ricky_unlocked";
    private static final String KEY_MELBA = "melba_unlocked";
    private static final String KEY_UNLOCK_ALL = "unlock_all";

    private static SpireConfig config;
    private static boolean bonnieUnlocked = false;
    private static boolean rickyUnlocked = false;
    private static boolean melbaUnlocked = false;
    private static boolean unlockAll = false;

    public static void load() {
        try {
            Properties defaults = new Properties();
            defaults.setProperty(KEY_BONNIE, "false");
            defaults.setProperty(KEY_RICKY, "false");
            defaults.setProperty(KEY_MELBA, "false");
            defaults.setProperty(KEY_UNLOCK_ALL, "false");

            config = new SpireConfig(BasicMod.modID, "eleensts_unlocks", defaults);
            config.load();

            bonnieUnlocked = config.getBool(KEY_BONNIE);
            rickyUnlocked = config.getBool(KEY_RICKY);
            melbaUnlocked = config.getBool(KEY_MELBA);
            unlockAll = config.getBool(KEY_UNLOCK_ALL);
        } catch (IOException e) {
            BasicMod.logger.error("Failed to load UnlockManager config", e);
        }
    }

    public static void save() {
        if (config == null) {
            return;
        }
        try {
            config.setBool(KEY_BONNIE, bonnieUnlocked);
            config.setBool(KEY_RICKY, rickyUnlocked);
            config.setBool(KEY_MELBA, melbaUnlocked);
            config.setBool(KEY_UNLOCK_ALL, unlockAll);
            config.save();
        } catch (IOException e) {
            BasicMod.logger.error("Failed to save UnlockManager config", e);
        }
    }

    public static boolean isUnlocked(String charId) {
        if (unlockAll || CHAR_ELEEN.equals(charId)) {
            return true;
        }
        if (CHAR_BONNIE.equals(charId)) return bonnieUnlocked;
        if (CHAR_RICKY.equals(charId)) return rickyUnlocked;
        if (CHAR_MELBA.equals(charId)) return melbaUnlocked;
        return false;
    }

    public static void unlock(String charId) {
        boolean changed = false;
        if (CHAR_BONNIE.equals(charId) && !bonnieUnlocked) {
            bonnieUnlocked = true;
            changed = true;
        } else if (CHAR_RICKY.equals(charId) && !rickyUnlocked) {
            rickyUnlocked = true;
            changed = true;
        } else if (CHAR_MELBA.equals(charId) && !melbaUnlocked) {
            melbaUnlocked = true;
            changed = true;
        }
        if (changed) {
            BasicMod.logger.info("Unlocked Eleenverse character: " + charId);
            save();
        }
    }

    public static boolean isUnlockAll() {
        return unlockAll;
    }

    public static void setUnlockAll(boolean value) {
        unlockAll = value;
        save();
    }

    /**
     * Called when the player clears Act 1 (defeats the Act 1 Boss).
     */
    public static void onAct1Cleared(AbstractPlayer.PlayerClass playerClass) {
        if (playerClass == Eleen.Meta.ELEEN) {
            unlock(CHAR_BONNIE);
        } else if (playerClass == Bonnie.Meta.BONNIE) {
            unlock(CHAR_RICKY);
        } else if (playerClass == Ricky.Meta.RICKY) {
            unlock(CHAR_MELBA);
        }
    }
}
