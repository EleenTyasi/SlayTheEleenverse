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
import eleensts.powers.BlinkPower;
import eleensts.powers.RepelPower;
import eleensts.util.ComboHelper;
import eleensts.util.EleenCardTags;

public class CataclysmFist extends CardUTIL {
    public static final String ID = makeID("CataclysmFist");

    public CataclysmFist() {
        super(ID, 2, CardType.ATTACK, CardRarity.RARE, CardTarget.ENEMY, Bonnie.Meta.CARD_COLOR);
        setDamage(16, 6);
        setMagic(2, 1); // Repel: 2 (+1 = 3)
        this.tags.add(EleenCardTags.PHYSICAL);
        this.tags.add(EleenCardTags.COMBO_3);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        boolean combo = ComboHelper.isAtStep(p, 2);
        addToBot(new DamageAction(m, new DamageInfo(p, damage, damageTypeForTurn), AbstractGameAction.AttackEffect.SMASH));
        if (combo) {
            addToBot(new ApplyPowerAction(p, p, new RepelPower(p, this.magicNumber), this.magicNumber));
            addToBot(new ApplyPowerAction(p, p, new BlinkPower(p, 2), 2));
            addToBot(new GainEnergyAction(2));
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
