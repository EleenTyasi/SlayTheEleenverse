package eleensts.cards.bonnie;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.CardUTIL;
import eleensts.character.Bonnie;
import eleensts.powers.RepelPower;

public class DefendBonnie extends CardUTIL {
    public static final String ID = makeID("DefendBonnie");

    public DefendBonnie() {
        super(ID, 1, CardType.SKILL, CardRarity.BASIC, CardTarget.SELF, Bonnie.Meta.CARD_COLOR);
        // Repel stacks: 1 (+1 = 2 on upgrade)
        setMagic(1, 1);
        this.tags.add(CardTags.STARTER_DEFEND);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new ApplyPowerAction(p, p, new RepelPower(p, this.magicNumber), this.magicNumber));
    }
}
