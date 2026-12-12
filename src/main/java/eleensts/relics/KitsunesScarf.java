package eleensts.relics;

import basemod.abstracts.CustomRelic;
import com.badlogic.gdx.graphics.Texture;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.actions.common.RelicAboveCreatureAction;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.BasicMod;
import eleensts.util.TextureLoader;

import java.util.HashSet;
import java.util.Set;

import static eleensts.BasicMod.makeID;

public class KitsunesScarf extends CustomRelic {
    public static final String ID = makeID("KitsunesScarf");

    private static final Texture IMG = TextureLoader.getTexture(BasicMod.relicPath("example.png"));
    private static final Texture OUTLINE = TextureLoader.getTexture(BasicMod.relicPath("example.png"));

    private final Set<AbstractMonster> paintedThisCombat = new HashSet<>();

    public KitsunesScarf() {
        super(ID, IMG, OUTLINE, RelicTier.STARTER, LandingSound.MAGICAL);
    }

    @Override
    public void atBattleStart() {
        paintedThisCombat.clear();
    }

    @Override
    public void onVictory() {
        paintedThisCombat.clear();
    }

    public void onEnemyPainted(AbstractMonster m) {
        if (m == null || paintedThisCombat.contains(m)) {
            return;
        }
        paintedThisCombat.add(m);
        int blockAmount = AbstractDungeon.player != null ? AbstractDungeon.player.masterDeck.size() : 0;
        if (blockAmount > 0) {
            this.flash();
            addToBot(new RelicAboveCreatureAction(AbstractDungeon.player, this));
            addToBot(new GainBlockAction(AbstractDungeon.player, AbstractDungeon.player, blockAmount));
        }
    }

    @Override
    public String getUpdatedDescription() {
        return DESCRIPTIONS[0];
    }
}
