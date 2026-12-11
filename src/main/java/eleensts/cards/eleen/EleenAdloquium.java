package eleensts.cards.eleen;

import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.actions.common.HealAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.vfx.combat.InflameEffect;
import eleensts.cards.CardUTIL;
import eleensts.character.Eleen;

public class EleenAdloquium extends CardUTIL {
    public static final String ID = makeID("Adloquium");

    // 5% Chance for a Crit
    private static final int CRIT_CHANCE = 5;

    public EleenAdloquium() {
        // ID, Cost, Type, Rarity, Target, Color, Explicit Art
        super(ID, 1, CardType.SKILL, CardRarity.RARE, CardTarget.SELF, Eleen.Meta.CARD_COLOR, "EleenAdloquium.png");

        setBlock(8);
        setCustomVar("H", 4); // "H" for Healing to match your !eleensts:H! string

        setInnate(true);
        setExhaust(true);

        tags.add(CardTags.HEALING);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        int finalBlock = block;
        int finalHeal = customVar("H");

        // Roll d100 (0-99). If less than 5, it's a Crit.
        if (AbstractDungeon.cardRandomRng.random(0, 99) < CRIT_CHANCE) {
            // The upgrade purely affects the Crit multiplier (2x -> 3x)
            int multiplier = upgraded ? 3 : 2;

            finalBlock *= multiplier;
            finalHeal *= multiplier;

        }

        addToBot(new GainBlockAction(p, p, finalBlock));
        addToBot(new HealAction(p, p, finalHeal));
    }
}