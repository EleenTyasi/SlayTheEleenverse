package eleensts.cards.bonnie;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.CardUTIL;
import eleensts.character.Bonnie;
import eleensts.util.EleenCardTags;
import eleensts.powers.BlinkPower;
import eleensts.powers.DodgeChancePower;
import eleensts.powers.RepelPower;
import eleensts.util.ComboHelper;

public class SideStep extends CardUTIL {
    public static final String ID = makeID("SideStep");

    public SideStep() {
        super(ID, 1, CardType.SKILL, CardRarity.COMMON, CardTarget.SELF, Bonnie.Meta.CARD_COLOR);
        setMagic(10, 5);
        this.tags.add(EleenCardTags.COMBO_2);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        boolean combo = ComboHelper.isAtStep(p, 1);
        addToBot(new ApplyPowerAction(p, p, new RepelPower(p, 1), 1));
        if (combo) {
            addToBot(new ApplyPowerAction(p, p, new BlinkPower(p, 1), 1));
            addToBot(new ApplyPowerAction(p, p, new DodgeChancePower(p, this.magicNumber), this.magicNumber));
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
