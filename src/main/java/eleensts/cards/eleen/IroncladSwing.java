package eleensts.cards.eleen;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.VulnerablePower;
import eleensts.cards.AssistCard;
import eleensts.character.Eleen;
import eleensts.util.EleenCardTags;

public class IroncladSwing extends AssistCard {
    public static final String ID = makeID("IroncladSwing");

    public IroncladSwing() {
        super(ID, 1, CardType.ATTACK, CardRarity.COMMON, CardTarget.ENEMY, Eleen.Meta.CARD_COLOR);

        // Damage: 7 (+3 = 10)
        setDamage(7, 3);
        // Vulnerable: 1 (+1 = 2)
        setMagic(1, 1);

        // Strike tag so it triggers Heavy Shot's guaranteed Hawk's Eye combo
        this.tags.add(CardTags.STRIKE);
        this.tags.add(EleenCardTags.PHYSICAL);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        addToBot(new DamageAction(m, new DamageInfo(p, this.damage, this.damageTypeForTurn), AbstractGameAction.AttackEffect.BLUNT_HEAVY));
        addToBot(new ApplyPowerAction(m, p, new VulnerablePower(m, this.magicNumber, false), this.magicNumber));
    }
}
