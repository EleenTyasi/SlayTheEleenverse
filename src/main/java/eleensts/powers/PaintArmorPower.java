package eleensts.powers;

import basemod.interfaces.CloneablePowerInterface;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.core.AbstractCreature;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.localization.PowerStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.AbstractPower;
import eleensts.BasicMod;
import eleensts.util.PaintHelper;

public class PaintArmorPower extends AbstractPower implements CloneablePowerInterface {
    public static final String POWER_ID = BasicMod.makeID("PaintArmorPower");
    private static final PowerStrings powerStrings = CardCrawlGame.languagePack.getPowerStrings(POWER_ID);
    public static final String NAME = powerStrings.NAME;
    public static final String[] DESCRIPTIONS = powerStrings.DESCRIPTIONS;

    public PaintArmorPower(AbstractCreature owner, int amount) {
        this.name = NAME;
        this.ID = POWER_ID;
        this.owner = owner;
        this.amount = Math.max(1, amount);
        this.type = PowerType.BUFF;
        this.loadRegion("platedarmor");
        updateDescription();
    }

    @Override
    public void atEndOfTurnPreEndTurnCards(boolean isPlayer) {
        if (!isPlayer || !(this.owner instanceof AbstractPlayer)) {
            return;
        }
        if (this.owner.currentBlock > 0) {
            boolean isOdd = (this.owner.currentBlock % 2) != 0;
            this.flash();
            for (AbstractMonster m : AbstractDungeon.getCurrRoom().monsters.monsters) {
                if (m != null && !m.isDeadOrEscaped()) {
                    PaintHelper.applyPaint((AbstractPlayer) this.owner, m, isOdd, this.amount);
                }
            }
        }
    }

    @Override
    public int onAttacked(DamageInfo info, int damageAmount) {
        if (this.owner instanceof AbstractPlayer
                && info != null
                && info.type == DamageInfo.DamageType.NORMAL
                && info.owner instanceof AbstractMonster
                && !info.owner.isDeadOrEscaped()
                && this.owner.currentBlock > 0) {
            boolean isOdd = (this.owner.currentBlock % 2) != 0;
            this.flash();
            PaintHelper.applyPaint((AbstractPlayer) this.owner, (AbstractMonster) info.owner, isOdd, this.amount);
        }
        return damageAmount;
    }

    @Override
    public void updateDescription() {
        this.description = DESCRIPTIONS[0] + this.amount + DESCRIPTIONS[1];
    }

    @Override
    public AbstractPower makeCopy() {
        return new PaintArmorPower(owner, amount);
    }
}
