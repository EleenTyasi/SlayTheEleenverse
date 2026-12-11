package eleensts.cards.eleen;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.defect.EvokeOrbAction;
import com.megacrit.cardcrawl.actions.defect.EvokeWithoutRemovingOrbAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.CardUTIL;
import eleensts.character.Eleen;
import eleensts.powers.AssistEnergyPower;
import eleensts.util.AssistHelper;

public class OrbShatter extends CardUTIL {
    public static final String ID = makeID("OrbShatter");

    public OrbShatter() {
        super(ID, 1, CardType.SKILL, CardRarity.UNCOMMON, CardTarget.SELF, Eleen.Meta.CARD_COLOR);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        if (p.hasOrb()) {
            if (upgraded) {
                addToBot(new EvokeWithoutRemovingOrbAction(1));
            }
            addToBot(new EvokeOrbAction(1));

            if (AssistHelper.hasAnyAssistCard(p) && AssistHelper.getAssistEnergy(p) < AssistEnergyPower.MAX_ASSIST_ENERGY) {
                addToBot(new ApplyPowerAction(p, p, new AssistEnergyPower(p, 1), 1));
            }
        }
    }
}
