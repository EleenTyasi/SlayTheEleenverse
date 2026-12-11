package eleensts.cards.eleen;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DamageAllEnemiesAction;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.CardUTIL;
import eleensts.character.Eleen;
import eleensts.powers.AstralFirePower;

public class EleenFireII extends CardUTIL {
    public static final String ID = makeID("FireII");

    public EleenFireII() {
        // ID, Cost, Type, Rarity, Target, Color, Explicit Art
        super(ID, 2, CardType.ATTACK, CardRarity.UNCOMMON, CardTarget.ALL_ENEMY, Eleen.Meta.CARD_COLOR, "EleenFireII.png");

        // Damage: 10 base, +4 on upgrade (14)
        setDamage(10, 4);
        this.isMultiDamage = true;
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        // Deal AOE fire damage
        addToBot(new DamageAllEnemiesAction(p, multiDamage, damageTypeForTurn, AbstractGameAction.AttackEffect.FIRE));

        // Apply the Astral Fire buff to self
        addToBot(new ApplyPowerAction(p, p, new AstralFirePower(p)));
    }
}