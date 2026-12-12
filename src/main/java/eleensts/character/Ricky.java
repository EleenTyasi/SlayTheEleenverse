package eleensts.character;

import basemod.BaseMod;
import basemod.abstracts.CustomPlayer;
import basemod.animations.AbstractAnimation;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.math.MathUtils;
import com.evacipated.cardcrawl.modthespire.lib.SpireEnum;
import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.core.EnergyManager;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.helpers.CardLibrary;
import com.megacrit.cardcrawl.helpers.FontHelper;
import com.megacrit.cardcrawl.helpers.ScreenShake;
import com.megacrit.cardcrawl.screens.CharSelectInfo;
import eleensts.cards.ricky.PainterlyThrust;
import eleensts.relics.KitsunesScarf;
import eleensts.util.SimpleEnergyOrb;

import java.util.ArrayList;

import static eleensts.BasicMod.characterPath;
import static eleensts.BasicMod.makeID;

public class Ricky extends CustomPlayer {
    public static final int ENERGY_PER_TURN = 4;
    public static final int MAX_HP = 75;
    public static final int STARTING_GOLD = 99;
    public static final int CARD_DRAW = 4;
    public static final int ORB_SLOTS = 0;

    private static final String CHAR_FOLDER = "ricky";
    private static final String ID = makeID("ricky");

    private static String[] getNames() { return CardCrawlGame.languagePack.getCharacterString(ID).NAMES; }
    private static String[] getText() { return CardCrawlGame.languagePack.getCharacterString(ID).TEXT; }

    public static class Meta {
        @SpireEnum
        public static PlayerClass RICKY;
        @SpireEnum(name = "CHARACTER_RICKY_DEEPPURPLE_COLOR")
        public static AbstractCard.CardColor CARD_COLOR;
        @SpireEnum(name = "CHARACTER_RICKY_DEEPPURPLE_COLOR") @SuppressWarnings("unused")
        public static CardLibrary.LibraryType LIBRARY_COLOR;

        private static final String CHAR_SELECT_BUTTON = characterPath(CHAR_FOLDER, "select/button.png");
        private static final String CHAR_SELECT_PORTRAIT = characterPath(CHAR_FOLDER, "select/portrait.png");

        private static final String BG_ATTACK = characterPath(CHAR_FOLDER, "cardback/bg_attack.png");
        private static final String BG_ATTACK_P = characterPath(CHAR_FOLDER, "cardback/bg_attack_p.png");
        private static final String BG_SKILL = characterPath(CHAR_FOLDER, "cardback/bg_skill.png");
        private static final String BG_SKILL_P = characterPath(CHAR_FOLDER, "cardback/bg_skill_p.png");
        private static final String BG_POWER = characterPath(CHAR_FOLDER, "cardback/bg_power.png");
        private static final String BG_POWER_P = characterPath(CHAR_FOLDER, "cardback/bg_power_p.png");
        private static final String ENERGY_ORB = characterPath(CHAR_FOLDER, "cardback/energy_orb.png");
        private static final String ENERGY_ORB_P = characterPath(CHAR_FOLDER, "cardback/energy_orb_p.png");
        private static final String SMALL_ORB = characterPath(CHAR_FOLDER, "cardback/small_orb.png");

        private static final Color cardColor = new Color(110f/255f, 60f/255f, 175f/255f, 1f);

        public static void registerColor() {
            BaseMod.addColor(CARD_COLOR, cardColor,
                    BG_ATTACK, BG_SKILL, BG_POWER, ENERGY_ORB,
                    BG_ATTACK_P, BG_SKILL_P, BG_POWER_P, ENERGY_ORB_P,
                    SMALL_ORB);
        }

        public static void registerCharacter() {
            BaseMod.addCharacter(new Ricky(), CHAR_SELECT_BUTTON, CHAR_SELECT_PORTRAIT);
        }
    }

    private static final String SHOULDER_1 = characterPath(CHAR_FOLDER, "shoulder.png");
    private static final String SHOULDER_2 = characterPath(CHAR_FOLDER, "shoulder2.png");
    private static final String CORPSE = characterPath(CHAR_FOLDER, "corpse.png");

    private final Color cardRenderColor = new Color(110f/255f, 60f/255f, 175f/255f, 1f);
    private final Color cardTrailColor = new Color(110f/255f, 60f/255f, 175f/255f, 1f);
    private final Color slashAttackColor = new Color(110f/255f, 60f/255f, 175f/255f, 1f);

    public Ricky() {
        super(getNames()[0], Meta.RICKY,
                SimpleEnergyOrb.forCharacter(CHAR_FOLDER),
                new AbstractAnimation() {
                    @Override
                    public Type type() {
                        return Type.NONE;
                    }
                });

        initializeClass(characterPath(CHAR_FOLDER, "ricky.png"),
                SHOULDER_2,
                SHOULDER_1,
                CORPSE,
                getLoadout(),
                20.0F, -20.0F, 200.0F, 250.0F,
                new EnergyManager(ENERGY_PER_TURN));

        dialogX = (drawX + 0.0F * Settings.scale);
        dialogY = (drawY + 220.0F * Settings.scale);
    }

    @Override
    public ArrayList<String> getStartingDeck() {
        ArrayList<String> retVal = new ArrayList<>();
        for (int i = 0; i < 4; i++) retVal.add(makeID("StrikeRicky"));
        for (int i = 0; i < 4; i++) retVal.add(makeID("DefendRicky"));
        retVal.add(makeID("PainterlyThrust"));
        retVal.add(makeID("Whiteout"));
        return retVal;
    }

    @Override
    public ArrayList<String> getStartingRelics() {
        ArrayList<String> retVal = new ArrayList<>();
        retVal.add(KitsunesScarf.ID);
        return retVal;
    }

    @Override
    public AbstractCard getStartCardForEvent() {
        return new PainterlyThrust();
    }

    @Override
    public int getAscensionMaxHPLoss() { return 4; }

    @Override
    public AbstractGameAction.AttackEffect[] getSpireHeartSlashEffect() {
        return new AbstractGameAction.AttackEffect[] {
                AbstractGameAction.AttackEffect.SLASH_DIAGONAL,
                AbstractGameAction.AttackEffect.SLASH_HORIZONTAL,
                AbstractGameAction.AttackEffect.SLASH_HEAVY
        };
    }

    @Override public Color getCardRenderColor() { return cardRenderColor; }
    @Override public Color getCardTrailColor() { return cardTrailColor; }
    @Override public Color getSlashAttackColor() { return slashAttackColor; }
    @Override public BitmapFont getEnergyNumFont() { return FontHelper.energyNumFontPurple; }

    @Override
    public void doCharSelectScreenSelectEffect() {
        CardCrawlGame.sound.playA("ATTACK_FAST", MathUtils.random(-0.2F, 0.2F));
        CardCrawlGame.screenShake.shake(ScreenShake.ShakeIntensity.MED, ScreenShake.ShakeDur.SHORT, false);
    }

    @Override public String getCustomModeCharacterButtonSoundKey() { return "ATTACK_FAST"; }
    @Override public String getLocalizedCharacterName() { return getNames()[0]; }
    @Override public String getTitle(PlayerClass playerClass) { return getNames()[1]; }
    @Override public String getSpireHeartText() { return getText()[1]; }
    @Override public String getVampireText() { return getText()[2]; }

    @Override
    public CharSelectInfo getLoadout() {
        return new CharSelectInfo(getNames()[0], getText()[0],
                MAX_HP, MAX_HP, ORB_SLOTS, STARTING_GOLD, CARD_DRAW, this,
                getStartingRelics(), getStartingDeck(), false);
    }

    @Override public AbstractCard.CardColor getCardColor() { return Meta.CARD_COLOR; }
    @Override public AbstractPlayer newInstance() { return new Ricky(); }
}
