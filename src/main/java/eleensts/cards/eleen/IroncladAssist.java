package eleensts.cards.eleen;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.LoseHPAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.DemonFormPower;
import eleensts.cards.AssistCard;
import eleensts.character.Eleen;

public class IroncladAssist extends AssistCard {
    public static final String ID = makeID("IroncladAssist");

    public IroncladAssist() {
        // ID, Cost, Type, Rarity, Target, Color, Explicit Art
        super(ID, 1, CardType.POWER, CardRarity.RARE, CardTarget.SELF, Eleen.Meta.CARD_COLOR, "EleenIroncladAssist.png");

        // magicNumber: HP Cost (5 base, -2 on upgrade = 3)
        setMagic(5, -2);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        // 1. Pay the blood price (magicNumber scales from 5 to 3 on upgrade)
        addToBot(new LoseHPAction(p, p, magicNumber));

        // 2. Summon the Ironclad's strength: Apply Demon Form (2 Strength per turn)
        addToBot(new ApplyPowerAction(p, p, new DemonFormPower(p, 2), 2));
    }
}