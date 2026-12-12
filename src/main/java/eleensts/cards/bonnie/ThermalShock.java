package eleensts.cards.bonnie;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.AbstractPower;
import eleensts.cards.CardUTIL;
import eleensts.character.Bonnie;
import eleensts.powers.BurnPower;
import eleensts.powers.RaspPower;
import eleensts.util.ComboHelper;
import eleensts.util.EleenCardTags;

public class ThermalShock extends CardUTIL {
    public static final String ID = makeID("ThermalShock");

    public ThermalShock() {
        super(ID, 2, CardType.ATTACK, CardRarity.RARE, CardTarget.ENEMY, Bonnie.Meta.CARD_COLOR);
        setDamage(14, 4);
        setMagic(2, 1); // Trigger Burn & Rasp 2 (3) times
        this.tags.add(EleenCardTags.EARTH);
        this.tags.add(EleenCardTags.COMBO_3);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        boolean combo = ComboHelper.isAtStep(p, 2);
        addToBot(new DamageAction(m, new DamageInfo(p, damage, damageTypeForTurn), AbstractGameAction.AttackEffect.FIRE));
        if (combo && m != null) {
            AbstractPower burn = m.getPower(BurnPower.POWER_ID);
            AbstractPower rasp = m.getPower(RaspPower.POWER_ID);
            for (int i = 0; i < this.magicNumber; i++) {
                if (burn instanceof BurnPower) ((BurnPower) burn).triggerBurn();
                if (rasp instanceof RaspPower) ((RaspPower) rasp).triggerRasp();
            }
            ComboHelper.finishCombo(p);
        }
    }

    @Override
    public void triggerOnGlowCheck() {
        this.glowColor = ComboHelper.isPlayerAtStep(2)
                ? AbstractCard.GOLD_BORDER_GLOW_COLOR.cpy()
                : AbstractCard.BLUE_BORDER_GLOW_COLOR.cpy();
    }
}
