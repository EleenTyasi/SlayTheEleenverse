package eleensts.cards.bonnie;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.actions.common.GainEnergyAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.CardUTIL;
import eleensts.character.Bonnie;
import eleensts.util.EleenCardTags;
import eleensts.powers.BlinkPower;
import eleensts.util.ComboHelper;

public class PhantomPivot extends CardUTIL {
    public static final String ID = makeID("PhantomPivot");

    public PhantomPivot() {
        super(ID, 0, CardType.SKILL, CardRarity.RARE, CardTarget.SELF, Bonnie.Meta.CARD_COLOR);
        setMagic(1, 1); // Energy on combo: 1 (+1 = 2)
        this.tags.add(EleenCardTags.COMBO_2);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        boolean combo = ComboHelper.isAtStep(p, 1);
        addToBot(new ApplyPowerAction(p, p, new BlinkPower(p, 1), 1));
        if (combo) {
            addToBot(new GainEnergyAction(this.magicNumber));
            addToBot(new DrawCardAction(p, 2));
            ComboHelper.advanceToStep2(p);
        }
    }

    @Override
    public void triggerOnGlowCheck() {
        this.glowColor = ComboHelper.isPlayerAtStep(1)
                ? AbstractCard.GOLD_BORDER_GLOW_COLOR.cpy()
                : AbstractCard.BLUE_BORDER_GLOW_COLOR.cpy();
    }
}
