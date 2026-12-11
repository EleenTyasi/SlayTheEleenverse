package eleensts.util;

import basemod.abstracts.CustomEnergyOrb;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.megacrit.cardcrawl.core.Settings;

/**
 * Minimal two-sprite Energy Orb with no VFX overlay:
 * - Draws fullTex when the player has Energy (enabled == true)
 * - Draws emptyTex when the player has 0 Energy (enabled == false)
 */
public class SimpleEnergyOrb extends CustomEnergyOrb {
    private static final float ORB_SIZE = 128.0F;
    private static Texture transparentTex;

    private final Texture fullTex;
    private final Texture emptyTex;

    public SimpleEnergyOrb(String fullPath, String emptyPath) {
        super(null, null, null);
        this.fullTex = TextureLoader.getTexture(fullPath);
        this.emptyTex = TextureLoader.getTexture(emptyPath);
    }

    /**
     * Convenience constructor that loads energyorb_full.png / full.png and
     * energyorb_empty.png / empty.png for a character folder, falling back to
     * layer1.png / layer1d.png if not yet created.
     */
    public static SimpleEnergyOrb forCharacter(String characterFolder) {
        String base = eleensts.BasicMod.characterPath(characterFolder, "energyorb/");
        String full = firstExisting(base + "energyorb_full.png", base + "full.png", base + "layer1.png");
        String empty = firstExisting(base + "energyorb_empty.png", base + "empty.png", base + "layer1d.png");
        return new SimpleEnergyOrb(full, empty);
    }

    private static String firstExisting(String... candidates) {
        for (int i = 0; i < candidates.length - 1; i++) {
            if (TextureLoader.getTextureNull(candidates[i]) != null) {
                return candidates[i];
            }
        }
        return candidates[candidates.length - 1];
    }

    private static Texture getTransparentTexture() {
        if (transparentTex == null) {
            Pixmap pm = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
            pm.setColor(0, 0, 0, 0);
            pm.fill();
            transparentTex = new Texture(pm);
            pm.dispose();
        }
        return transparentTex;
    }

    @Override
    public void renderOrb(SpriteBatch sb, boolean enabled, float current_x, float current_y) {
        Texture tex = enabled ? fullTex : emptyTex;
        if (tex == null) {
            return;
        }
        sb.setColor(Color.WHITE);
        float half = ORB_SIZE / 2.0F;
        sb.draw(
                tex,
                current_x - half,
                current_y - half,
                half,
                half,
                ORB_SIZE,
                ORB_SIZE,
                Settings.scale,
                Settings.scale,
                0.0F,
                0,
                0,
                tex.getWidth(),
                tex.getHeight(),
                false,
                false
        );
    }

    @Override
    public void updateOrb(int energyCount) {
        // Static 2-sprite orb; no per-frame rotation needed.
    }

    @Override
    public Texture getEnergyImage() {
        return getTransparentTexture();
    }
}
