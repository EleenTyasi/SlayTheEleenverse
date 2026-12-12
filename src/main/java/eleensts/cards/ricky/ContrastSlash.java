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

public class ContrastSlash extends CardUTIL {
    public static final String ID = makeID("ContrastSlash");

    public ContrastSlash() {
        super(ID, 1, CardType.ATTACK, CardRarity.COMMON, CardTarget.ENEMY, Ricky.Meta.CARD_COLOR);
        setDamage(8, 3);
        setMagic(6, 2);
        this.tags.add(EleenCardTags.PHYSICAL);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        boolean hasPaint = m.hasPower(BlackPaintPower.POWER_ID) || m.hasPower(WhitePaintPower.POWER_ID);
        addToBot(new DamageAction(m, new DamageInfo(p, hasPaint ? damage + magicNumber : damage, damageTypeForTurn), AbstractGameAction.AttackEffect.SLASH_HEAVY));
        if (hasPaint) PaintHelper.flipPaint(p, m);
    }

}
