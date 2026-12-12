package eleensts.relics;

import basemod.abstracts.CustomRelic;
import com.badlogic.gdx.graphics.Texture;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.GainEnergyAction;
import com.megacrit.cardcrawl.actions.common.RelicAboveCreatureAction;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import eleensts.BasicMod;
import eleensts.powers.BlinkPower;
import eleensts.powers.DodgeChancePower;
import eleensts.util.TextureLoader;

import static eleensts.BasicMod.makeID;

public class PhantomKnuckles extends CustomRelic {
    public static final String ID = makeID("PhantomKnuckles");

    private static final Texture IMG = TextureLoader.getTexture(BasicMod.relicPath("example.png"));
    private static final Texture OUTLINE = TextureLoader.getTexture(BasicMod.relicPath("example.png"));

    public PhantomKnuckles() {
        super(ID, IMG, OUTLINE, RelicTier.BOSS, LandingSound.MAGICAL);
    }

    @Override
    public void atBattleStart() {
        this.flash();
        addToBot(new RelicAboveCreatureAction(AbstractDungeon.player, this));
        addToBot(new GainEnergyAction(1));
        addToBot(new ApplyPowerAction(AbstractDungeon.player, AbstractDungeon.player,
                new DodgeChancePower(AbstractDungeon.player, 25), 25));
        addToBot(new ApplyPowerAction(AbstractDungeon.player, AbstractDungeon.player,
                new BlinkPower(AbstractDungeon.player, 2), 2));
    }

    @Override
    public void obtain() {
        if (AbstractDungeon.player.hasRelic(IllusionistsKnuckles.ID)) {
            for (int i = 0; i < AbstractDungeon.player.relics.size(); ++i) {
                if (AbstractDungeon.player.relics.get(i).relicId.equals(IllusionistsKnuckles.ID)) {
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
        return DESCRIPTIONS[0] + " " + DESCRIPTIONS[1];
    }

    @Override
    public boolean canSpawn() {
        return AbstractDungeon.player.hasRelic(IllusionistsKnuckles.ID);
    }
}
