package eleensts.powers;

import basemod.interfaces.CloneablePowerInterface;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.localization.PowerStrings;
import com.megacrit.cardcrawl.powers.AbstractPower;
import eleensts.BasicMod;

public class CadmiumOverdrivePower extends AbstractPower implements CloneablePowerInterface {
    public static final String POWER_ID = BasicMod.makeID("CadmiumOverdrivePower");
    private static final PowerStrings powerStrings = CardCrawlGame.languagePack.getPowerStrings(POWER_ID);
    public static final String NAME = powerStrings.NAME;
    public static final String[] DESCRIPTIONS = powerStrings.DESCRIPTIONS;

    public CadmiumOverdrivePower(AbstractCreature owner, int poisonBonus) {
        this.name = NAME;
        this.ID = POWER_ID;
        this.owner = owner;
        this.amount = poisonBonus;
        this.type = PowerType.BUFF;
        this.loadRegion("envenom");
        updateDescription();
    }

    public int getExtraPoison() {
        return this.amount;
    }

    public int getExtraCrumble() {
        return Math.max(1, this.amount / 3);
    }

    @Override
    public void updateDescription() {
        this.description = DESCRIPTIONS[0] + getExtraPoison() + DESCRIPTIONS[1] + getExtraCrumble() + DESCRIPTIONS[2];
    }

    @Override
    public AbstractPower makeCopy() {
        return new CadmiumOverdrivePower(owner, amount);
    }
}
