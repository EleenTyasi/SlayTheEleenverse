package eleensts.relics;

import basemod.abstracts.CustomRelic;
import com.badlogic.gdx.graphics.Texture;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.actions.common.RelicAboveCreatureAction;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.BasicMod;
import eleensts.util.TextureLoader;

import java.util.HashSet;
import java.util.Set;

import static eleensts.BasicMod.makeID;

public class NineTailedScarf extends CustomRelic {
    public static final String ID = makeID("NineTailedScarf");

    private static final Texture IMG = TextureLoader.getTexture(BasicMod.relicPath("example.png"));
    private static final Texture OUTLINE = TextureLoader.getTexture(BasicMod.relicPath("example.png"));

    private final Set<AbstractMonster> paintedThisCombat = new HashSet<>();

    public NineTailedScarf() {
        super(ID, IMG, OUTLINE, RelicTier.BOSS, LandingSound.MAGICAL);
    }

    @Override
    public void atBattleStart() {
        paintedThisCombat.clear();
        this.flash();
        addToBot(new RelicAboveCreatureAction(AbstractDungeon.player, this));
        addToBot(new DrawCardAction(AbstractDungeon.player, 1));
    }

    @Override
    public void onVictory() {
        paintedThisCombat.clear();
    }

    public void onEnemyPainted(AbstractMonster m, boolean flipped) {
        if (m == null) {
            return;
        }
        boolean firstTime = !paintedThisCombat.contains(m);
        if (firstTime) {
            paintedThisCombat.add(m);
        }
        if (firstTime || flipped) {
            int blockAmount = AbstractDungeon.player != null ? AbstractDungeon.player.masterDeck.size() : 0;
            if (blockAmount > 0) {
                this.flash();
                addToBot(new RelicAboveCreatureAction(AbstractDungeon.player, this));
                addToBot(new GainBlockAction(AbstractDungeon.player, AbstractDungeon.player, blockAmount));
            }
        }
    }

    @Override
    public void obtain() {
        if (AbstractDungeon.player.hasRelic(KitsunesScarf.ID)) {
            for (int i = 0; i < AbstractDungeon.player.relics.size(); ++i) {
                if (AbstractDungeon.player.relics.get(i).relicId.equals(KitsunesScarf.ID)) {
                    instantObtain(AbstractDungeon.player, i, true);
                    break;
                }
            }
        } else {
            super.obtain();
        }
    }

    @Override
    public boolean canSpawn() {
        return AbstractDungeon.player.hasRelic(KitsunesScarf.ID);
    }

    @Override
    public String getUpdatedDescription() {
        return DESCRIPTIONS[0] + " " + DESCRIPTIONS[1];
    }
}
