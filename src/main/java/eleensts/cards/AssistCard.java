package eleensts.cards;

import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.util.AssistHelper;
import eleensts.util.EleenCardTags;

public abstract class AssistCard extends CardUTIL {
    public AssistCard(String ID, int cost, CardType type, CardRarity rarity, CardTarget target, CardColor color) {
        super(ID, cost, type, rarity, target, color);
        this.tags.add(EleenCardTags.ASSIST);
    }

    public AssistCard(String ID, int cost, CardType type, CardRarity rarity, CardTarget target, CardColor color, String explicitArt) {
        super(ID, cost, type, rarity, target, color, explicitArt);
        this.tags.add(EleenCardTags.ASSIST);
    }

    @Override
    public boolean canUse(AbstractPlayer p, AbstractMonster m) {
        if (!super.canUse(p, m)) {
            return false;
        }
        if (AssistHelper.getAssistEnergy(p) < 1) {
            this.cantUseMessage = "I need Assist Energy.";
            return false;
        }
        return true;
    }
}
