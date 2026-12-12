package eleensts.powers;

import basemod.interfaces.CloneablePowerInterface;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.localization.PowerStrings;
import com.megacrit.cardcrawl.powers.AbstractPower;
import eleensts.BasicMod;

public class WhitePaintStancePower extends AbstractPower implements CloneablePowerInterface {
    public static final String POWER_ID = BasicMod.makeID("WhitePaintStancePower");
    private static final PowerStrings powerStrings = CardCrawlGame.languagePack.getPowerStrings(POWER_ID);
    public static final String NAME = powerStrings.NAME;
    public static final String[] DESCRIPTIONS = powerStrings.DESCRIPTIONS;

    public static final int BLOCK_BONUS = 2;
    public static final int LIGHT_BONUS = 2;

    public WhitePaintStancePower(AbstractCreature owner) {
        this.name = NAME;
        this.ID = POWER_ID;
        this.owner = owner;
        this.amount = -1;
        this.type = PowerType.BUFF;
        this.loadRegion("nirvana");
        updateDescription();
    }

    @Override
    public float modifyBlock(float blockAmount) {
        if (blockAmount <= 0.0f) {
            return blockAmount;
        }
        return blockAmount + BLOCK_BONUS;
    }

    @Override
    public void updateDescription() {
        this.description = DESCRIPTIONS[0] + BLOCK_BONUS + DESCRIPTIONS[1] + LIGHT_BONUS + DESCRIPTIONS[2];
    }

    @Override
    public AbstractPower makeCopy() {
        return new WhitePaintStancePower(owner);
    }
}
