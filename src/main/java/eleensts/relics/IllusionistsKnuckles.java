package eleensts.relics;

import basemod.abstracts.CustomRelic;
import com.badlogic.gdx.graphics.Texture;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.RelicAboveCreatureAction;
import com.megacrit.cardcrawl.actions.unique.LoseEnergyAction;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import eleensts.BasicMod;
import eleensts.powers.BlinkPower;
import eleensts.powers.DodgeChancePower;
import eleensts.util.TextureLoader;

import static eleensts.BasicMod.makeID;

public class IllusionistsKnuckles extends CustomRelic {
    public static final String ID = makeID("IllusionistsKnuckles");

    private static final Texture IMG = TextureLoader.getTexture(BasicMod.relicPath("example.png"));
    private static final Texture OUTLINE = TextureLoader.getTexture(BasicMod.relicPath("example.png"));

    public IllusionistsKnuckles() {
        super(ID, IMG, OUTLINE, RelicTier.STARTER, LandingSound.SOLID);
    }

    @Override
    public void atBattleStart() {
        this.flash();
        addToBot(new RelicAboveCreatureAction(AbstractDungeon.player, this));
        // 2 Energy on Turn 1, 3 Energy on subsequent turns
        addToBot(new LoseEnergyAction(1));
        addToBot(new ApplyPowerAction(AbstractDungeon.player, AbstractDungeon.player,
                new DodgeChancePower(AbstractDungeon.player, 15), 15));
        addToBot(new ApplyPowerAction(AbstractDungeon.player, AbstractDungeon.player,
                new BlinkPower(AbstractDungeon.player, 1), 1));
    }

    @Override
    public String getUpdatedDescription() {
        return DESCRIPTIONS[0];
    }
}
