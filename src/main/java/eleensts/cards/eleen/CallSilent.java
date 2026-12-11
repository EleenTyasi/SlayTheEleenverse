package eleensts.cards.eleen;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.PoisonPower;
import com.megacrit.cardcrawl.powers.WeakPower;
import eleensts.cards.AssistCard;
import eleensts.character.Eleen;
import eleensts.util.EleenCardTags;

public class CallSilent extends AssistCard {
    public static final String ID = makeID("CallSilent");

    public CallSilent() {
        super(ID, 1, CardType.ATTACK, CardRarity.COMMON, CardTarget.ENEMY, Eleen.Meta.CARD_COLOR);

        // Damage: 7 (+3 = 10)
        setDamage(7, 3);
        // Poison: 2 (+1 = 3)
        setMagic(2, 1);
        // Weak: 1 (+1 = 2)
        setCustomVar("W", 1, 1);
        this.tags.add(EleenCardTags.PHYSICAL);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new DamageAction(m, new DamageInfo(p, this.damage, this.damageTypeForTurn), AbstractGameAction.AttackEffect.SLASH_HORIZONTAL));
        addToBot(new ApplyPowerAction(m, p, new PoisonPower(m, p, this.magicNumber), this.magicNumber, AbstractGameAction.AttackEffect.POISON));
        addToBot(new ApplyPowerAction(m, p, new WeakPower(m, customVar("W"), false), customVar("W")));
    }
}
