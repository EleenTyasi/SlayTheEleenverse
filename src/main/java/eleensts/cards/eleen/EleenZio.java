package eleensts.cards.eleen;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.AttackDamageRandomEnemyAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.CardUTIL;
import eleensts.character.Eleen;

public class EleenZio extends CardUTIL {
    public static final String ID = makeID("Zio");

    public EleenZio() {
        // ID, Cost, Type, Rarity, Target, Color, Explicit Art
        super(ID, 1, CardType.ATTACK, CardRarity.COMMON, CardTarget.ALL_ENEMY, Eleen.Meta.CARD_COLOR, "EleenZio.png");

        // Damage: 3 (Stays 3 on upgrade)
        setDamage(3);

        // Hits: 3 base, +1 on upgrade (Total 4)
        setMagic(3, 1);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        // Repeat the random lightning strike based on magicNumber
        for (int i = 0; i < magicNumber; i++) {
            addToBot(new AttackDamageRandomEnemyAction(this, AbstractGameAction.AttackEffect.LIGHTNING));
        }
    }
}