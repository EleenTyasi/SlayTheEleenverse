package eleensts.cards.bonnie;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DrawCardAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.CardUTIL;
import eleensts.character.Bonnie;
import eleensts.util.EleenCardTags;
import eleensts.powers.DodgeChancePower;
import eleensts.util.ComboHelper;

public class IllusionFeint extends CardUTIL {
    public static final String ID = makeID("IllusionFeint");

    public IllusionFeint() {
        super(ID, 0, CardType.SKILL, CardRarity.UNCOMMON, CardTarget.SELF, Bonnie.Meta.CARD_COLOR);
        setMagic(10, 5);
        this.tags.add(EleenCardTags.COMBO_1);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new ApplyPowerAction(p, p, new DodgeChancePower(p, this.magicNumber), this.magicNumber));
        addToBot(new DrawCardAction(p, 1));
        ComboHelper.setStep1(p);
    }
}
