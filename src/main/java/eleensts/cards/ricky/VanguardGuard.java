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

public class VanguardGuard extends CardUTIL {
    public static final String ID = makeID("VanguardGuard");

    public VanguardGuard() {
        super(ID, 1, CardType.SKILL, CardRarity.UNCOMMON, CardTarget.SELF, Ricky.Meta.CARD_COLOR);
        setBlock(10, 4);
        setMagic(6, 2);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        int totalBlock = p.hasPower(BerserkPower.POWER_ID) ? block + magicNumber : block;
        addToBot(new GainBlockAction(p, p, totalBlock));
    }

}
