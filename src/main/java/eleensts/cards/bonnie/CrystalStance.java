package eleensts.cards.bonnie;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.CardUTIL;
import eleensts.character.Bonnie;
import eleensts.util.EleenCardTags;
import eleensts.powers.EarthResonancePower;
import eleensts.powers.RepelPower;
import eleensts.util.ComboHelper;

public class CrystalStance extends CardUTIL {
    public static final String ID = makeID("CrystalStance");

    public CrystalStance() {
        super(ID, 1, CardType.SKILL, CardRarity.UNCOMMON, CardTarget.SELF, Bonnie.Meta.CARD_COLOR);
        setMagic(1, 1);
        setCustomVar("ER", 4, 2);
        this.tags.add(EleenCardTags.COMBO_1);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new ApplyPowerAction(p, p, new RepelPower(p, this.magicNumber), this.magicNumber));
        addToBot(new ApplyPowerAction(p, p, new EarthResonancePower(p, customVar("ER")), customVar("ER")));
        ComboHelper.setStep1(p);
    }
}
