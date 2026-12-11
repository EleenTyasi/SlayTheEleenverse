package eleensts.relics;

import basemod.abstracts.CustomRelic;
import com.badlogic.gdx.graphics.Texture;
import com.megacrit.cardcrawl.actions.common.HealAction;
import com.megacrit.cardcrawl.actions.common.RelicAboveCreatureAction;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.BasicMod;
import eleensts.util.TextureLoader;

public class PlushmagicProgenitor extends CustomRelic {
    public static final String NAME = "PlushmagicProgenitor";
    public static final String ID = BasicMod.makeID(NAME);

    // Use explicit texture loading to prevent NullPointerExceptions during render
    private static final Texture IMG = TextureLoader.getTexture(BasicMod.relicPath("Progenitor.png"));
    private static final Texture OUTLINE = TextureLoader.getTexture(BasicMod.relicPath("ProgenitorOutline.png"));

    public PlushmagicProgenitor() {
        // Pass the loaded textures directly
        super(ID, IMG, OUTLINE, RelicTier.STARTER, LandingSound.MAGICAL);
    }

    @Override
    public void onMonsterDeath(AbstractMonster m) {
        if ((m.isDying || m.currentHealth <= 0) && !m.halfDead && !m.hasPower("Minion")) {
            if (m.type == AbstractMonster.EnemyType.ELITE || m.type == AbstractMonster.EnemyType.BOSS) {
                flash();
                addToBot(new RelicAboveCreatureAction(AbstractDungeon.player, this));
                AbstractDungeon.player.increaseMaxHp(5, true);
            } else {
                flash();
                addToBot(new RelicAboveCreatureAction(AbstractDungeon.player, this));
                addToBot(new HealAction(AbstractDungeon.player, AbstractDungeon.player, 2));
            }
        }
    }

    @Override
    public String getUpdatedDescription() {
        return DESCRIPTIONS[0];
    }
}