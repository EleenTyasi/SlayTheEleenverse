package eleensts.powers;

import basemod.interfaces.CloneablePowerInterface;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.megacrit.cardcrawl.actions.common.RemoveSpecificPowerAction;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.powers.AbstractPower;
import eleensts.BasicMod;
import eleensts.util.TextureLoader;

public class BloodProtectraPower extends BasePower implements CloneablePowerInterface {
    public static final String POWER_ID = BasicMod.makeID("BloodProtectraPower");

    public BloodProtectraPower(AbstractCreature owner, int amount) {
        super(POWER_ID, PowerType.BUFF, true, owner, null, amount, false, false);

        Texture protectTex = TextureLoader.getPowerTexture("protect");
        if (protectTex != null) {
            this.region48 = new TextureAtlas.AtlasRegion(protectTex, 0, 0, protectTex.getWidth(), protectTex.getHeight());
            this.region128 = new TextureAtlas.AtlasRegion(protectTex, 0, 0, protectTex.getWidth(), protectTex.getHeight());
        } else {
            this.loadRegion("buffer");
        }

        updateDescription();
    }

    @Override
    public int onLoseHp(int damageAmount) {
        // Returns half the damage (integer division rounds down, e.g., 1 dmg becomes 0)
        return damageAmount / 2;
    }

    @Override
    public void atEndOfRound() {
        if (this.amount == 0) {
            addToBot(new RemoveSpecificPowerAction(this.owner, this.owner, this.ID));
        } else {
            this.reducePower(1);
        }
    }

    @Override
    public void updateDescription() {
        description = DESCRIPTIONS[0] + amount + (amount == 1 ? DESCRIPTIONS[1] : DESCRIPTIONS[2]);
    }

    @Override
    public AbstractPower makeCopy() {
        return new BloodProtectraPower(owner, amount);
    }
}
