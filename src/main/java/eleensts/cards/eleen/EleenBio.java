package eleensts.cards.eleen;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.HealAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.PoisonPower;
import eleensts.cards.CardUTIL;
import eleensts.character.Eleen;

public class EleenBio extends CardUTIL {
    public static final String ID = makeID("EleenBio");

    public EleenBio() {
        // ID, Cost, Type, Rarity, Target, Color, Explicit Art
        super(ID, 1, CardType.SKILL, CardRarity.COMMON, CardTarget.ENEMY, Eleen.Meta.CARD_COLOR);

        setMagic(5, 2);       // Poison: 5 base, +2 on upgrade (7)
        setCustomVar("H", 5);  // Healing: 5 (referenced via !eleensts:H!)

        // Logic: Base does NOT exhaust, Upgrade DOES exhaust.
        setExhaust(false, true);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        // Apply Poison to target
        addToBot(new ApplyPowerAction(m, p, new PoisonPower(m, p, magicNumber), magicNumber, AbstractGameAction.AttackEffect.POISON));

        // Only heal if the card is upgraded
        if (upgraded) {
            addToBot(new HealAction(p, p, customVar("H")));
        }
    }
}