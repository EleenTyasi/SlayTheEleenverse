package eleensts.util;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.RemoveSpecificPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.AbstractPower;
import com.megacrit.cardcrawl.powers.PoisonPower;
import com.megacrit.cardcrawl.relics.AbstractRelic;
import eleensts.powers.BlackPaintPower;
import eleensts.powers.BlackPaintStancePower;
import eleensts.powers.CadmiumOverdrivePower;
import eleensts.powers.ChiaroscuroPower;
import eleensts.powers.CrumblePower;
import eleensts.powers.WhitePaintPower;
import eleensts.powers.WhitePaintStancePower;
import eleensts.relics.KitsunesScarf;
import eleensts.relics.NineTailedScarf;

public class PaintHelper {
    public static final int BASE_CADMIUM_POISON = 6;
    public static final int BASE_CADMIUM_CRUMBLE = 2;

    public static boolean inWhiteStance(AbstractPlayer p) {
        return p != null && p.hasPower(WhitePaintStancePower.POWER_ID);
    }

    public static boolean inBlackStance(AbstractPlayer p) {
        return p != null && p.hasPower(BlackPaintStancePower.POWER_ID);
    }

    public static boolean inAnyStance(AbstractPlayer p) {
        return inWhiteStance(p) || inBlackStance(p);
    }

    public static void enterWhiteStance(AbstractPlayer p) {
        if (p == null) return;
        AbstractDungeon.actionManager.addToBottom(new AbstractGameAction() {
            @Override
            public void update() {
                if (p.hasPower(BlackPaintStancePower.POWER_ID)) {
                    addToTop(new RemoveSpecificPowerAction(p, p, BlackPaintStancePower.POWER_ID));
                }
                if (!p.hasPower(WhitePaintStancePower.POWER_ID)) {
                    addToTop(new ApplyPowerAction(p, p, new WhitePaintStancePower(p)));
                }
                this.isDone = true;
            }
        });
    }

    public static void enterBlackStance(AbstractPlayer p) {
        if (p == null) return;
        AbstractDungeon.actionManager.addToBottom(new AbstractGameAction() {
            @Override
            public void update() {
                if (p.hasPower(WhitePaintStancePower.POWER_ID)) {
                    addToTop(new RemoveSpecificPowerAction(p, p, WhitePaintStancePower.POWER_ID));
                }
                if (!p.hasPower(BlackPaintStancePower.POWER_ID)) {
                    addToTop(new ApplyPowerAction(p, p, new BlackPaintStancePower(p)));
                }
                this.isDone = true;
            }
        });
    }

    public static void swapStance(AbstractPlayer p) {
        if (p == null) return;
        AbstractDungeon.actionManager.addToBottom(new AbstractGameAction() {
            @Override
            public void update() {
                if (p.hasPower(WhitePaintStancePower.POWER_ID)) {
                    addToTop(new ApplyPowerAction(p, p, new BlackPaintStancePower(p)));
                    addToTop(new RemoveSpecificPowerAction(p, p, WhitePaintStancePower.POWER_ID));
                } else {
                    if (p.hasPower(BlackPaintStancePower.POWER_ID)) {
                        addToTop(new RemoveSpecificPowerAction(p, p, BlackPaintStancePower.POWER_ID));
                    }
                    addToTop(new ApplyPowerAction(p, p, new WhitePaintStancePower(p)));
                }
                this.isDone = true;
            }
        });
    }

    /**
     * Applies White Paint (whitePaint = true) or Black Paint (whitePaint = false) to an enemy.
     * Handles mutually exclusive overwriting (Paint Flip), Kitsune's Scarf / Nine-Tailed Scarf,
     * Chiaroscuro flip damage, and Cadmium Colors (every 3 stacks of the same color).
     */
    public static void applyPaint(AbstractPlayer p, AbstractMonster m, boolean whitePaint, int stacks) {
        if (p == null || m == null || stacks <= 0) return;
        AbstractDungeon.actionManager.addToBottom(new AbstractGameAction() {
            @Override
            public void update() {
                if (m.isDeadOrEscaped()) {
                    this.isDone = true;
                    return;
                }

                String sameId = whitePaint ? WhitePaintPower.POWER_ID : BlackPaintPower.POWER_ID;
                String oppId = whitePaint ? BlackPaintPower.POWER_ID : WhitePaintPower.POWER_ID;

                boolean flipped = m.hasPower(oppId);
                int oldStacks = 0;
                if (flipped) {
                    addToTop(new RemoveSpecificPowerAction(m, p, oppId));
                } else if (m.hasPower(sameId)) {
                    oldStacks = m.getPower(sameId).amount;
                }

                AbstractPower newPaint = whitePaint
                        ? new WhitePaintPower(m, stacks)
                        : new BlackPaintPower(m, stacks);
                addToTop(new ApplyPowerAction(m, p, newPaint, stacks));

                // Notify relics (Kitsune's Scarf / Nine-Tailed Scarf)
                for (AbstractRelic r : p.relics) {
                    if (r instanceof KitsunesScarf) {
                        ((KitsunesScarf) r).onEnemyPainted(m);
                    } else if (r instanceof NineTailedScarf) {
                        ((NineTailedScarf) r).onEnemyPainted(m, flipped);
                    }
                }

                // Notify Chiaroscuro flip power
                if (flipped) {
                    AbstractPower chiaroscuro = p.getPower(ChiaroscuroPower.POWER_ID);
                    if (chiaroscuro instanceof ChiaroscuroPower) {
                        ((ChiaroscuroPower) chiaroscuro).onPaintFlip(m);
                    }
                }

                // Cadmium Colors: every 3 stacks of the same color triggers Poison (Black) or Crumble (White)
                int newTotal = oldStacks + stacks;
                int procs = (newTotal / 3) - (oldStacks / 3);
                if (procs > 0) {
                    int extraPoison = 0;
                    int extraCrumble = 0;
                    AbstractPower overdrive = p.getPower(CadmiumOverdrivePower.POWER_ID);
                    if (overdrive instanceof CadmiumOverdrivePower) {
                        extraPoison = ((CadmiumOverdrivePower) overdrive).getExtraPoison();
                        extraCrumble = ((CadmiumOverdrivePower) overdrive).getExtraCrumble();
                    }

                    if (whitePaint) {
                        int crumbleTurns = (BASE_CADMIUM_CRUMBLE + extraCrumble) * procs;
                        addToBot(new ApplyPowerAction(m, p, new CrumblePower(m, crumbleTurns), crumbleTurns));
                    } else {
                        int poisonAmt = (BASE_CADMIUM_POISON + extraPoison) * procs;
                        addToBot(new ApplyPowerAction(m, p, new PoisonPower(m, p, poisonAmt), poisonAmt));
                    }
                }

                this.isDone = true;
            }
        });
    }

    /**
     * Flips an enemy's current Paint color if painted. Returns true if the enemy currently has a Paint color.
     */
    public static boolean flipPaint(AbstractPlayer p, AbstractMonster m) {
        if (p == null || m == null || m.isDeadOrEscaped()) return false;
        if (m.hasPower(BlackPaintPower.POWER_ID)) {
            applyPaint(p, m, true, 1);
            return true;
        } else if (m.hasPower(WhitePaintPower.POWER_ID)) {
            applyPaint(p, m, false, 1);
            return true;
        }
        return false;
    }
}
