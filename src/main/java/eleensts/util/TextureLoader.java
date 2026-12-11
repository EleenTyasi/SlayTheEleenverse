package eleensts.util;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.megacrit.cardcrawl.cards.AbstractCard;

import java.util.HashMap;
import java.util.Locale;

import static eleensts.BasicMod.*;

public class TextureLoader {
    private static final HashMap<String, Texture> textures = new HashMap<>();

    /**
     * @param filePath - String path to the texture you want to load relative to resources,
     * Example: imagePath("missing.png")
     * @return <b>com.badlogic.gdx.graphics.Texture</b> - The texture from the path provided, or a "missing image" texture if it doesn't exist.
     */
    public static Texture getTexture(final String filePath) {
        return getTexture(filePath, true);
    }

    /**
     * @param filePath - String path to the texture you want to load relative to resources,
     * Example: imagePath("missing.png")
     * @param linear - Whether the image should use a linear or nearest filter for scaling.
     * @return <b>com.badlogic.gdx.graphics.Texture</b> - The texture from the path provided, or a "missing image" texture if it doesn't exist.
     */
    public static Texture getTexture(final String filePath, boolean linear) {
        if (textures.get(filePath) == null) {
            try {
                loadTexture(filePath, linear);
            } catch (GdxRuntimeException e) {
                logger.info("Failed to find texture " + filePath, e);
                Texture missing = getTextureNull(imagePath("missing.png"), false);
                if (missing == null) {
                    logger.info("missing.png is missing, should be at " + imagePath("missing.png"));
                }
                return missing;
            }
        }
        Texture t = textures.get(filePath);
        if (t != null && t.getTextureObjectHandle() == 0) {
            textures.remove(filePath);
            t = getTexture(filePath, linear);
        }
        return t;
    }

    /**
     * @param filePath - String path to the texture you want to load relative to resources,
     * Example: imagePath("missing.png")
     * @return <b>com.badlogic.gdx.graphics.Texture</b> - The texture from the path provided, or null if it doesn't exist.
     */
    public static Texture getTextureNull(final String filePath) {
        return getTextureNull(filePath, true);
    }

    /**
     * @param filePath - String path to the texture you want to load relative to resources,
     * Example: imagePath("missing.png")
     * @param linear - Whether the image should use a linear or nearest filter for scaling.
     * @return <b>com.badlogic.gdx.graphics.Texture</b> - The texture from the path provided, or null if it doesn't exist.
     */
    public static Texture getTextureNull(final String filePath, boolean linear) {
        if (!textures.containsKey(filePath)) {
            try {
                loadTexture(filePath, linear);
            } catch (GdxRuntimeException e) {
                textures.put(filePath, null);
            }
        }
        Texture t = textures.get(filePath);
        if (t != null && t.getTextureObjectHandle() == 0) {
            textures.remove(filePath);
            t = getTextureNull(filePath, linear);
        }
        return t;
    }

    public static String getCardTextureString(final String cardName, final AbstractCard.CardType cardType)
    {
        return getCardTextureString(null, cardName, cardType);
    }

    public static String getCardTextureString(final String characterFolder, final String cardName, final AbstractCard.CardType cardType)
    {
        String typeFolder = cardType.name().toLowerCase(Locale.ROOT);

        // 1. Check character-specific card art folder first (images/cards/<char>/<type>/<name>.png)
        if (characterFolder != null && !characterFolder.isEmpty()) {
            String charTexture = imagePath("cards/" + characterFolder + "/" + typeFolder + "/" + cardName + ".png");
            if (Gdx.files.internal(charTexture).exists()) {
                return charTexture;
            }
        }

        // 2. Check shared card art folder (images/cards/<type>/<name>.png)
        String textureString = imagePath("cards/" + typeFolder + "/" + cardName + ".png");
        if (Gdx.files.internal(textureString).exists()) {
            return textureString;
        }

        // 3. Fall back to shared default card art for that type
        switch (cardType) {
            case ATTACK:
                return imagePath("cards/attack/default.png");
            case POWER:
                return imagePath("cards/power/default.png");
            default:
                return imagePath("cards/skill/default.png");
        }
    }

    private static void loadTexture(final String textureString) throws GdxRuntimeException {
        loadTexture(textureString, false);
    }

    private static void loadTexture(final String textureString, boolean linearFilter) throws GdxRuntimeException {
        Texture texture = new Texture(textureString);
        if (linearFilter)
        {
            texture.setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
        }
        else
        {
            texture.setFilter(Texture.TextureFilter.Nearest, Texture.TextureFilter.Nearest);
        }
        logger.info("Loaded texture " + textureString);
        textures.put(textureString, texture);
    }

    public static Texture getPowerTexture(final String powerName)
    {
        String textureString = powerPath(powerName + ".png");
        return getTexture(textureString);
    }
    public static Texture getHiDefPowerTexture(final String powerName)
    {
        String textureString = powerPath("large/" + powerName + ".png");
        return getTextureNull(textureString);
    }
}