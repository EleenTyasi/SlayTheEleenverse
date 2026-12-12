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

public class MonochromeBurst extends CardUTIL {
    public static final String ID = makeID("MonochromeBurst");

    public MonochromeBurst() {
        super(ID, 2, CardType.ATTACK, CardRarity.UNCOMMON, CardTarget.ENEMY, Ricky.Meta.CARD_COLOR);
        setDamage(14, 5);
        this.tags.add(EleenCardTags.LIGHT);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        boolean hadBlack = m.hasPower(BlackPaintPower.POWER_ID);
        addToBot(new DamageAction(m, new DamageInfo(p, damage, damageTypeForTurn), AbstractGameAction.AttackEffect.FIRE));
        if (hadBlack) {
            PaintHelper.applyPaint(p, m, true, 1);
            addToBot(new DrawCardAction(p, 2));
        }
    }

}
