package eleensts.relics;

import basemod.abstracts.CustomRelic;
import com.badlogic.gdx.graphics.Texture;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import eleensts.BasicMod;
import eleensts.cards.eleen.VorpalNeedle;
import eleensts.util.TextureLoader;

import static eleensts.BasicMod.makeID;

public class HealersNeedlegun extends CustomRelic {
    public static final String ID = makeID("HealersNeedlegun");

    // Use TextureLoader for consistency and safe asset management
    private static final Texture IMG = TextureLoader.getTexture(BasicMod.relicPath("Needlegun.png"));
    private static final Texture OUTLINE = TextureLoader.getTexture(BasicMod.relicPath("NeedlegunOutline.png"));

    public HealersNeedlegun() {
        super(ID, IMG, OUTLINE, RelicTier.COMMON, LandingSound.CLINK);
    }

    @Override
    public void onRefreshHand() {
        // Ensure needles in hand cost 0 whenever the hand is refreshed
        for (AbstractCard c : AbstractDungeon.player.hand.group) {
            if (c.cardID.equals(VorpalNeedle.ID)) {
                updateNeedleCost(c);
            }
        }
    }

    @Override
    public void onCardDraw(AbstractCard c) {
        // Update cost immediately upon drawing to prevent visual flicker
        if (c.cardID.equals(VorpalNeedle.ID)) {
            updateNeedleCost(c);
        }
    }

    /**
     * Helper method to centralize cost modification logic.
     */
    private void updateNeedleCost(AbstractCard c) {
        if (c.cost != 0) {
            c.cost = 0;
            c.costForTurn = 0;
            c.isCostModified = true;
        }
    }

    @Override
    public String getUpdatedDescription() {
        return DESCRIPTIONS[0];
    }
}