package eleensts.util;

import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.powers.AbstractPower;
import eleensts.powers.AssistEnergyPower;

public class AssistHelper {
    public static boolean isAssistCard(AbstractCard card) {
        return card != null && card.hasTag(EleenCardTags.ASSIST);
    }

    public static int getAssistEnergy(AbstractPlayer p) {
        if (p == null) {
            return 0;
        }
        AbstractPower power = p.getPower(AssistEnergyPower.POWER_ID);
        return power != null ? power.amount : 0;
    }

    public static boolean hasAnyAssistCard(AbstractPlayer p) {
        if (p == null) {
            return false;
        }
        for (AbstractCard c : p.hand.group) {
            if (isAssistCard(c)) return true;
        }
        for (AbstractCard c : p.drawPile.group) {
            if (isAssistCard(c)) return true;
        }
        for (AbstractCard c : p.discardPile.group) {
            if (isAssistCard(c)) return true;
        }
        for (AbstractCard c : p.exhaustPile.group) {
            if (isAssistCard(c)) return true;
        }
        return false;
    }
}
