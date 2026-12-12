package eleensts.cards.bonnie;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.actions.common.GainEnergyAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.CardUTIL;
import eleensts.character.Bonnie;
import eleensts.powers.RaspPower;
import eleensts.util.ComboHelper;
import eleensts.util.EleenCardTags;

public class ShatterKnee extends CardUTIL {
    public static final String ID = makeID("ShatterKnee");

    public ShatterKnee() {
        super(ID, 1, CardType.ATTACK, CardRarity.UNCOMMON, CardTarget.ENEMY, Bonnie.Meta.CARD_COLOR);
        setDamage(7, 3);
        setMagic(4, 2);
        this.tags.add(EleenCardTags.PHYSICAL);
        this.tags.add(EleenCardTags.COMBO_2);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        boolean combo = ComboHelper.isAtStep(p, 1);
        addToBot(new DamageAction(m, new DamageInfo(p, damage, damageTypeForTurn), AbstractGameAction.AttackEffect.BLUNT_HEAVY));
        if (combo) {
            addToBot(new ApplyPowerAction(m, p, new RaspPower(m, p, this.magicNumber), this.magicNumber));
            addToBot(new GainEnergyAction(1));
            ComboHelper.advanceToStep2(p);
        }
    }

    @Override
    public void triggerOnGlowCheck() {
        this.glowColor = ComboHelper.isPlayerAtStep(1)
                ? AbstractCard.GOLD_BORDER_GLOW_COLOR.cpy()
                : AbstractCard.BLUE_BORDER_GLOW_COLOR.cpy();
    }
}
