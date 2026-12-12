package eleensts.cards.bonnie;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.actions.common.DamageAllEnemiesAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.CardUTIL;
import eleensts.character.Bonnie;
import eleensts.powers.AstralFirePower;
import eleensts.powers.BurnPower;
import eleensts.util.ComboHelper;
import eleensts.util.EleenCardTags;

public class SolarFlareKick extends CardUTIL {
    public static final String ID = makeID("SolarFlareKick");

    public SolarFlareKick() {
        super(ID, 1, CardType.ATTACK, CardRarity.UNCOMMON, CardTarget.ALL_ENEMY, Bonnie.Meta.CARD_COLOR);
        setDamage(8, 3);
        setMagic(5, 2);
        this.isMultiDamage = true;
        this.tags.add(EleenCardTags.PHYSICAL);
        this.tags.add(EleenCardTags.COMBO_3);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        boolean combo = ComboHelper.isAtStep(p, 2);
        addToBot(new DamageAllEnemiesAction(p, multiDamage, damageTypeForTurn, AbstractGameAction.AttackEffect.FIRE));
        if (combo) {
            for (AbstractMonster mo : AbstractDungeon.getCurrRoom().monsters.monsters) {
                if (!mo.isDeadOrEscaped()) {
                    addToBot(new ApplyPowerAction(mo, p, new BurnPower(mo, p, this.magicNumber), this.magicNumber));
                }
            }
            addToBot(new ApplyPowerAction(p, p, new AstralFirePower(p)));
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
