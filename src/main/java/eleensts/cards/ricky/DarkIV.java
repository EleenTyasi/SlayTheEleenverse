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

public class DarkIV extends CardUTIL {
    public static final String ID = makeID("DarkIV");

    public DarkIV() {
        super(ID, 2, CardType.ATTACK, CardRarity.UNCOMMON, CardTarget.ENEMY, Ricky.Meta.CARD_COLOR);
        setDamage(18, 6);
        setMagic(9, 3);
        this.tags.add(EleenCardTags.DARK);
        this.tags.add(EleenCardTags.COMBO_2);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        boolean combo = ComboHelper.isAtStep(p, 1);
        int totalDmg = combo ? damage + magicNumber : damage;
        addToBot(new DamageAction(m, new DamageInfo(p, totalDmg, damageTypeForTurn), AbstractGameAction.AttackEffect.POISON));
        if (combo) {
            addToBot(new ApplyPowerAction(m, p, new WeakPower(m, 2, false), 2));
            ComboHelper.advanceToStep2(p);
        }
    }

    @Override
    public boolean canUse(AbstractPlayer p, AbstractMonster m) {
        if (!super.canUse(p, m)) return false;
        if (!PaintHelper.inBlackStance(p)) {
            this.cantUseMessage = "Requires Black Paint Stance.";
            return false;
        }
        return true;
    }

    @Override
    public void triggerOnGlowCheck() {
        this.glowColor = ComboHelper.isPlayerAtStep(1)
                ? AbstractCard.GOLD_BORDER_GLOW_COLOR.cpy()
                : AbstractCard.BLUE_BORDER_GLOW_COLOR.cpy();
    }

}
