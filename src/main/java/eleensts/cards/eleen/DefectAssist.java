package eleensts.cards.eleen;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.defect.ChannelAction;
import com.megacrit.cardcrawl.actions.defect.IncreaseMaxOrbAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.orbs.Dark;
import eleensts.cards.AssistCard;
import eleensts.character.Eleen;
import eleensts.powers.DelayedEvokePower;

public class DefectAssist extends AssistCard {
    public static final String ID = makeID("DefectAssist");

    public DefectAssist() {
        // ID, Cost, Type, Rarity, Target, Color, Explicit Art
        super(ID, 1, CardType.SKILL, CardRarity.RARE, CardTarget.SELF, Eleen.Meta.CARD_COLOR, "DefectAssist.png");

        // magicNumber: 1 at base (1 slot, 1 orb), +1 on upgrade (2 slots, 2 orbs)
        setMagic(1, 1);
        setExhaust(true);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        // 1. Give Eleen Orb Slots based on magicNumber
        addToBot(new IncreaseMaxOrbAction(this.magicNumber));

        // 2. Channel Dark orbs based on magicNumber
        for (int i = 0; i < this.magicNumber; i++) {
            addToBot(new ChannelAction(new Dark()));
        }

        // 3. Apply the timer power.
        // We use this.upgraded to pass the recurring logic to the power.
        addToBot(new ApplyPowerAction(p, p,
                new DelayedEvokePower(p, 3, this.upgraded), 3));
    }
}