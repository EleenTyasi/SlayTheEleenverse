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

public class ChalkShatter extends CardUTIL {
    public static final String ID = makeID("ChalkShatter");

    public ChalkShatter() {
        super(ID, 1, CardType.ATTACK, CardRarity.COMMON, CardTarget.ENEMY, Ricky.Meta.CARD_COLOR);
        setDamage(7, 3);
        setMagic(7, 3);
        this.tags.add(EleenCardTags.LIGHT);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        boolean crumbled = m.hasPower(CrumblePower.POWER_ID);
        addToBot(new DamageAction(m, new DamageInfo(p, crumbled ? damage + magicNumber : damage, damageTypeForTurn), AbstractGameAction.AttackEffect.BLUNT_HEAVY));
        PaintHelper.applyPaint(p, m, true, 1);
    }

}
