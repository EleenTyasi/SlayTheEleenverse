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

public class InkingMistake extends CardUTIL {
    public static final String ID = makeID("InkingMistake");

    public InkingMistake() {
        super(ID, 2, CardType.ATTACK, CardRarity.UNCOMMON, CardTarget.ENEMY, Ricky.Meta.CARD_COLOR);
        setDamage(12, 4);
        setMagic(10, 4);
        this.tags.add(EleenCardTags.PHYSICAL);
        this.tags.add(EleenCardTags.COMBO_3);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        boolean combo = ComboHelper.isAtStep(p, 2);
        int totalDmg = combo ? damage + magicNumber : damage;
        addToBot(new DamageAction(m, new DamageInfo(p, totalDmg, damageTypeForTurn), AbstractGameAction.AttackEffect.BLUNT_HEAVY));
        PaintHelper.applyPaint(p, m, true, 2);
        if (combo) {
            addToBot(new ApplyPowerAction(m, p, new WeakPower(m, 2, false), 2));
            ComboHelper.finishCombo(p);
        }
    }

    @Override
    public void triggerOnGlowCheck() {
        this.glowColor = ComboHelper.isPlayerAtStep(2)
                ? AbstractCard.GOLD_BORDER_GLOW_COLOR.cpy()
                : AbstractCard.BLUE_BORDER_GLOW_COLOR.cpy();
    }

}
