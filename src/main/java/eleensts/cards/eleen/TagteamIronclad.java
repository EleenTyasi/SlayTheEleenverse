package eleensts.cards.eleen;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.FlameBarrierPower;
import eleensts.cards.AssistCard;
import eleensts.character.Eleen;

public class TagteamIronclad extends AssistCard {
    public static final String ID = makeID("TagteamIronclad");

    public TagteamIronclad() {
        super(ID, 2, CardType.SKILL, CardRarity.UNCOMMON, CardTarget.SELF, Eleen.Meta.CARD_COLOR);

        // Block: 10 (+3 = 13)
        setBlock(10, 3);
        // Flame Barrier thorns damage: 4 (+2 = 6)
        setMagic(4, 2);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new GainBlockAction(p, p, this.block));
        addToBot(new ApplyPowerAction(p, p, new FlameBarrierPower(p, this.magicNumber), this.magicNumber));
    }
}
