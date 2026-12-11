package eleensts.cards.eleen;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.CardUTIL;
import eleensts.character.Eleen;
import eleensts.powers.PrestidigitationPower;

public class StatusCardBlock extends CardUTIL {
    public static final String ID = makeID("StatusCardBlock");

    public StatusCardBlock() {
        // ID, Cost, Type, Rarity, Target, Color
        super(ID, 1, CardType.POWER, CardRarity.UNCOMMON, CardTarget.SELF, Eleen.Meta.CARD_COLOR);

        // magicNumber is the power rank/stacks (1 base, +1 on upgrade = 2)
        setMagic(1, 1);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new ApplyPowerAction(p, p, new PrestidigitationPower(p, this.magicNumber), this.magicNumber));
    }
}