package eleensts.powers;

import basemod.interfaces.CloneablePowerInterface;
import com.megacrit.cardcrawl.actions.common.RemoveSpecificPowerAction;
import com.megacrit.cardcrawl.actions.utility.UseCardAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.localization.PowerStrings;
import com.megacrit.cardcrawl.powers.AbstractPower;
import eleensts.BasicMod;
import eleensts.util.EleenCardTags;

/**
 * Tracks Bonnie's fragile branching 1-2-3 Combo state:
 * - amount == 1: Combo Step 1 active (playing anything other than a Combo 2 or Combo 1 card drops the combo)
 * - amount == 2: Combo Step 2 active (playing anything other than a Combo 3 or Combo 1 card drops the combo)
 */
public class ComboStatePower extends AbstractPower implements CloneablePowerInterface {
    public static final String POWER_ID = BasicMod.makeID("ComboStatePower");
    private static final PowerStrings powerStrings = CardCrawlGame.languagePack.getPowerStrings(POWER_ID);
    public static final String NAME = powerStrings.NAME;
    public static final String[] DESCRIPTIONS = powerStrings.DESCRIPTIONS;

    public ComboStatePower(AbstractCreature owner, int step) {
        this.name = NAME;
        this.ID = POWER_ID;
        this.owner = owner;
        this.amount = Math.max(1, Math.min(2, step));
        this.type = PowerType.BUFF;

        this.loadRegion("accuracy");
        updateDescription();
    }

    public void setStep(int step) {
        this.fontScale = 8.0F;
        this.amount = Math.max(1, Math.min(2, step));
        updateDescription();
    }

    @Override
    public void onUseCard(AbstractCard card, UseCardAction action) {
        if (card == null || card.purgeOnUse) {
            return;
        }
        // Fragile combo: if the played card isn't the next step (or a fresh Combo 1 opener), drop the combo!
        if (this.amount == 1) {
            if (!card.hasTag(EleenCardTags.COMBO_2) && !card.hasTag(EleenCardTags.COMBO_1)) {
                addToTop(new RemoveSpecificPowerAction(this.owner, this.owner, this));
            }
        } else if (this.amount == 2) {
            if (!card.hasTag(EleenCardTags.COMBO_3) && !card.hasTag(EleenCardTags.COMBO_1)) {
                addToTop(new RemoveSpecificPowerAction(this.owner, this.owner, this));
            }
        }
    }

    @Override
    public void stackPower(int stackAmount) {
        setStep(stackAmount);
    }

    @Override
    public void updateDescription() {
        if (this.amount == 1) {
            this.description = DESCRIPTIONS[0];
        } else {
            this.description = DESCRIPTIONS[1];
        }
    }

    @Override
    public AbstractPower makeCopy() {
        return new ComboStatePower(owner, amount);
    }
}
