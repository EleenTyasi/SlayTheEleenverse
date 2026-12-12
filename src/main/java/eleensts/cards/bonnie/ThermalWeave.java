package eleensts.cards.bonnie;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.CardUTIL;
import eleensts.character.Bonnie;
import eleensts.util.EleenCardTags;
import eleensts.powers.BurnPower;
import eleensts.powers.RaspPower;
import eleensts.util.ComboHelper;

public class ThermalWeave extends CardUTIL {
    public static final String ID = makeID("ThermalWeave");

    public ThermalWeave() {
        super(ID, 1, CardType.SKILL, CardRarity.UNCOMMON, CardTarget.ENEMY, Bonnie.Meta.CARD_COLOR);
        setMagic(2, 1);
        this.tags.add(EleenCardTags.COMBO_2);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        boolean combo = ComboHelper.isAtStep(p, 1);
        int amount = combo ? this.magicNumber * 2 : this.magicNumber;
        addToBot(new ApplyPowerAction(m, p, new BurnPower(m, p, amount), amount));
        addToBot(new ApplyPowerAction(m, p, new RaspPower(m, p, amount), amount));
        if (combo) {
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
