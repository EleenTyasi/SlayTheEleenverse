package eleensts.cards.eleen;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.FrailPower;
import com.megacrit.cardcrawl.powers.WeakPower;
import eleensts.cards.CardUTIL;
import eleensts.character.Eleen;

public class ViciousMockery extends CardUTIL {
    public static final String ID = makeID("ViciousMockery");

    public ViciousMockery() {
        // ID, Cost, Type, Rarity, Target, Color, Explicit Art
        super(ID, 1, CardType.ATTACK, CardRarity.UNCOMMON, CardTarget.ENEMY, Eleen.Meta.CARD_COLOR);

        // Damage: 4 base, +4 on upgrade (8)
        setDamage(4, 4);

        // magicNumber (Debuffs): 3 base, +1 on upgrade (4)
        setMagic(3, 1);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        // Deal the "psychic" damage
        // BLUNT_LIGHT is a good choice for a verbal smack, but feel free to try AttackEffect.NONE
        // if you want to pair it with a custom sound effect later!
        addToBot(new DamageAction(m, new DamageInfo(p, damage, damageTypeForTurn), AbstractGameAction.AttackEffect.BLUNT_LIGHT));

        // Apply Weak and Frail (The Slay the Spire equivalent of "Disadvantage")
        addToBot(new ApplyPowerAction(m, p, new WeakPower(m, magicNumber, false), magicNumber));
        addToBot(new ApplyPowerAction(m, p, new FrailPower(m, magicNumber, false), magicNumber));
    }
}