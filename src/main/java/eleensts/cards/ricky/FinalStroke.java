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

public class FinalStroke extends CardUTIL {
    public static final String ID = makeID("FinalStroke");

    public FinalStroke() {
        super(ID, 2, CardType.ATTACK, CardRarity.RARE, CardTarget.ENEMY, Ricky.Meta.CARD_COLOR);
        setDamage(18, 6);
        setMagic(6, 2);
        this.tags.add(EleenCardTags.PHYSICAL);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        int count = 0;
        if (PaintHelper.inAnyStance(p)) count++;
        if (p.hasPower(BerserkPower.POWER_ID)) count++;
        if (m.hasPower(BlackPaintPower.POWER_ID) || m.hasPower(WhitePaintPower.POWER_ID)) count++;
        if (m.hasPower(CrumblePower.POWER_ID)) count++;
        int totalDmg = damage + (count * magicNumber);
        addToBot(new DamageAction(m, new DamageInfo(p, totalDmg, damageTypeForTurn), AbstractGameAction.AttackEffect.SLASH_HEAVY));
    }

}
