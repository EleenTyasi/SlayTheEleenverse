package eleensts.cards.eleen;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.CardUTIL;
import eleensts.character.Eleen;

public class EleenBufu extends CardUTIL {
    public static final String ID = makeID("Bufu");

    public EleenBufu() {
        // ID, Cost, Type, Rarity, Target, Color, Explicit Art
        super(ID, 1, CardType.ATTACK, CardRarity.COMMON, CardTarget.ENEMY, Eleen.Meta.CARD_COLOR, "EleenBufu.png");

        // Damage: 5 base, +3 on upgrade (8)
        setDamage(5, 3);

        // Block: 7 base, +4 on upgrade (11)
        setBlock(7, 4);

        // Sets the card to become Innate only when upgraded
        setInnate(false, true);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new DamageAction(m, new DamageInfo(p, damage, damageTypeForTurn), AbstractGameAction.AttackEffect.BLUNT_LIGHT));
        addToBot(new GainBlockAction(p, p, block));
    }
}