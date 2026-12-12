package eleensts.util;

import com.evacipated.cardcrawl.modthespire.lib.SpireEnum;
import com.megacrit.cardcrawl.cards.AbstractCard;

public class EleenCardTags {
    @SpireEnum
    public static AbstractCard.CardTags ASSIST;

    @SpireEnum
    public static AbstractCard.CardTags PHYSICAL;

    @SpireEnum
    public static AbstractCard.CardTags EARTH;

    @SpireEnum
    public static AbstractCard.CardTags COMBO_1;

    @SpireEnum
    public static AbstractCard.CardTags COMBO_2;

    @SpireEnum
    public static AbstractCard.CardTags COMBO_3;

    @SpireEnum
    public static AbstractCard.CardTags LIGHT;

    @SpireEnum
    public static AbstractCard.CardTags DARK;

    public static boolean isPhysicalAttack(AbstractCard card) {
        if (card == null || card.type != AbstractCard.CardType.ATTACK) {
            return false;
        }
        return card.hasTag(PHYSICAL)
                || card.hasTag(AbstractCard.CardTags.STRIKE)
                || "Shiv".equals(card.cardID);
    }

    public static boolean isMagicalAttack(AbstractCard card) {
        return card != null
                && card.type == AbstractCard.CardType.ATTACK
                && !isPhysicalAttack(card);
    }
}
