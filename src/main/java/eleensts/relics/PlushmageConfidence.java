package eleensts.relics;

import basemod.abstracts.CustomRelic;
import com.badlogic.gdx.graphics.Texture;
import com.megacrit.cardcrawl.actions.common.HealAction;
import com.megacrit.cardcrawl.actions.common.RelicAboveCreatureAction;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.BasicMod;
import eleensts.util.TextureLoader;

import static eleensts.BasicMod.makeID;

public class PlushmageConfidence extends CustomRelic {
    public static final String ID = makeID("PlushmageConfidence");

    // Switch to TextureLoader for consistency and crash-prevention
    private static final Texture IMG = TextureLoader.getTexture(BasicMod.relicPath("Confidence.png"));
    private static final Texture OUTLINE = TextureLoader.getTexture(BasicMod.relicPath("ConfidenceOutline.png"));

    public PlushmageConfidence() {
        super(ID, IMG, OUTLINE, RelicTier.BOSS, LandingSound.MAGICAL);
    }

    @Override
    public void onMonsterDeath(AbstractMonster m) {
        // Added the Minion check and halfDead check to prevent infinite scaling exploits
        if ((m.isDying || m.currentHealth <= 0) && !m.halfDead && !m.hasPower("Minion")) {
            if (m.type == AbstractMonster.EnemyType.BOSS || m.type == AbstractMonster.EnemyType.ELITE) {
                this.flash();
                addToBot(new RelicAboveCreatureAction(AbstractDungeon.player, this));
                AbstractDungeon.player.increaseMaxHp(10, true);
            } else {
                this.flash();
                addToBot(new RelicAboveCreatureAction(AbstractDungeon.player, this));
                addToBot(new HealAction(AbstractDungeon.player, AbstractDungeon.player, 4));
            }
        }
    }

    @Override
    public void obtain() {
        if (AbstractDungeon.player.hasRelic(PlushmagicProgenitor.ID)) {
            for (int i = 0; i < AbstractDungeon.player.relics.size(); ++i) {
                if (AbstractDungeon.player.relics.get(i).relicId.equals(PlushmagicProgenitor.ID)) {
                    instantObtain(AbstractDungeon.player, i, true);
                    break;
                }
            }
        } else {
            super.obtain();
        }
    }

    @Override
    public String getUpdatedDescription() {
        // Usually, Boss relics show the whole description.
        // Index 0 is "Replaces...", Index 1 is the effect.
        return DESCRIPTIONS[0] + " " + DESCRIPTIONS[1];
    }

    @Override
    public boolean canSpawn() {
        return AbstractDungeon.player.hasRelic(PlushmagicProgenitor.ID);
    }
}