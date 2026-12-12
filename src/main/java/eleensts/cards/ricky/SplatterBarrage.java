package eleensts.cards.ricky;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.*;
import com.megacrit.cardcrawl.actions.unique.RetainCardsAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.*;
import eleensts.cards.CardUTIL;
import eleensts.character.Ricky;
import eleensts.powers.*;
import eleensts.powers.BerserkPower;
import eleensts.util.ComboHelper;
import eleensts.util.EleenCardTags;
import eleensts.util.PaintHelper;

public class SplatterBarrage extends CardUTIL {
    public static final String ID = makeID("SplatterBarrage");

    public SplatterBarrage() {
        super(ID, 2, CardType.ATTACK, CardRarity.UNCOMMON, CardTarget.ALL_ENEMY, Ricky.Meta.CARD_COLOR);
        setDamage(5, 2);
        this.tags.add(EleenCardTags.PHYSICAL);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        boolean white = PaintHelper.inWhiteStance(p);
        for (int i = 0; i < 3; i++) {
            addToBot(new AbstractGameAction() {
                @Override public void update() {
                    AbstractMonster target = AbstractDungeon.getMonsters().getRandomMonster(null, true, AbstractDungeon.cardRandomRng);
                    if (target != null && !target.isDeadOrEscaped()) {
                        addToTop(new DamageAction(target, new DamageInfo(p, damage, damageTypeForTurn), AbstractGameAction.AttackEffect.SLASH_DIAGONAL));
                        PaintHelper.applyPaint(p, target, white, 1);
                    }
                    this.isDone = true;
                }
            });
        }
    }

}
