package eleensts.cards.bonnie;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.CardUTIL;
import eleensts.character.Bonnie;
import eleensts.util.EleenCardTags;

public class ArmorCrush extends CardUTIL {
    public static final String ID = makeID("ArmorCrush");

    public ArmorCrush() {
        super(ID, 2, CardType.ATTACK, CardRarity.RARE, CardTarget.ENEMY, Bonnie.Meta.CARD_COLOR);
        setDamage(30, 10);
        setExhaust(true);
        this.tags.add(EleenCardTags.PHYSICAL);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        // Discard half of the draw pile (rounded up)
        addToBot(new AbstractGameAction() {
            @Override
            public void update() {
                int toDiscard = (p.drawPile.size() + 1) / 2;
                for (int i = 0; i < toDiscard && !p.drawPile.isEmpty(); i++) {
                    AbstractCard c = p.drawPile.getRandomCard(AbstractDungeon.cardRandomRng);
                    if (c != null) {
                        p.drawPile.moveToDiscardPile(c);
                        c.triggerOnManualDiscard();
                    }
                }
                this.isDone = true;
            }
        });

        addToBot(new DamageAction(m, new DamageInfo(p, damage, damageTypeForTurn), AbstractGameAction.AttackEffect.SMASH));
    }
}
