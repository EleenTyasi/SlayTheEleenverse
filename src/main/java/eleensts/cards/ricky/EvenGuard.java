package eleensts.cards.ricky;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.*;
import com.megacrit.cardcrawl.actions.unique.RetainCardsAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.*;
import eleensts.cards.CardUTIL;
import eleensts.character.Ricky;
import eleensts.powers.*;
import eleensts.powers.BerserkPower;
import eleensts.util.ComboHelper;
import eleensts.util.EleenCardTags;
import eleensts.util.PaintHelper;

public class EvenGuard extends CardUTIL {
    public static final String ID = makeID("EvenGuard");

    public EvenGuard() {
        super(ID, 1, CardType.SKILL, CardRarity.COMMON, CardTarget.SELF, Ricky.Meta.CARD_COLOR);
        setBlock(8, 2);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new GainBlockAction(p, p, block));
        addToBot(new AbstractGameAction() {
            @Override public void update() {
                if (p.currentBlock > 0 && (p.currentBlock % 2) == 0) {
                    addToTop(new ApplyPowerAction(p, p, new EnergizedPower(p, 1), 1));
                }
                this.isDone = true;
            }
        });
    }

}
