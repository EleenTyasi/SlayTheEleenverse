package eleensts.cards.eleen;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.EnergizedBluePower;
import eleensts.cards.AssistCard;
import eleensts.character.Eleen;

public class TagteamDefect extends AssistCard {
    public static final String ID = makeID("TagteamDefect");

    public TagteamDefect() {
        super(ID, 1, CardType.SKILL, CardRarity.COMMON, CardTarget.SELF, Eleen.Meta.CARD_COLOR);

        // Block: 7 (+3 = 10)
        setBlock(7, 3);
        // Next turn Energy: 1
        setMagic(1);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new GainBlockAction(p, p, this.block));
        addToBot(new ApplyPowerAction(p, p, new EnergizedBluePower(p, this.magicNumber), this.magicNumber));
    }
}
