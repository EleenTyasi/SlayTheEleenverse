package eleensts.cards.eleen;

import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.LoseHPAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.ArtifactPower;
import eleensts.cards.CardUTIL;
import eleensts.character.Eleen;

public class BloodShell extends CardUTIL {
    public static final String ID = makeID("Shell");

    public BloodShell() {
        // ID, Cost, Type, Rarity, Target, Color, Explicit Art
        super(ID, 1, CardType.SKILL, CardRarity.RARE, CardTarget.SELF, Eleen.Meta.CARD_COLOR, "BloodShell.png");

        setMagic(3, 1);             // Artifact amount: 3, +1 on upgrade
        setCustomVar("HPC", 5, -1); // HP Cost: 5, -1 on upgrade (4)
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        // Pay the HP first
        addToBot(new LoseHPAction(p, p, customVar("HPC")));

        // Then gain the Artifact
        addToBot(new ApplyPowerAction(p, p, new ArtifactPower(p, magicNumber), magicNumber));
    }
}