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

public class HeavyCoat extends CardUTIL {
    public static final String ID = makeID("HeavyCoat");

    public HeavyCoat() {
        super(ID, 2, CardType.SKILL, CardRarity.UNCOMMON, CardTarget.ENEMY, Ricky.Meta.CARD_COLOR);
        setMagic(3, 1);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        boolean white = m.hasPower(WhitePaintPower.POWER_ID);
        PaintHelper.applyPaint(p, m, white, magicNumber);
    }

}
