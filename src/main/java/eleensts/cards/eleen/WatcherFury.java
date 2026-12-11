package eleensts.cards.eleen;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.DamageAction;
import com.megacrit.cardcrawl.actions.watcher.ChangeStanceAction;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.AssistCard;
import eleensts.character.Eleen;
import eleensts.util.EleenCardTags;

public class WatcherFury extends AssistCard {
    public static final String ID = makeID("WatcherFury");

    public WatcherFury() {
        super(ID, 1, CardType.ATTACK, CardRarity.UNCOMMON, CardTarget.ENEMY, Eleen.Meta.CARD_COLOR);

        // Damage: 3 per hit
        setDamage(3);
        // Hits: 3 (+1 = 4)
        setMagic(3, 1);
        this.tags.add(EleenCardTags.PHYSICAL);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        for (int i = 0; i < this.magicNumber; i++) {
            addToBot(new DamageAction(m, new DamageInfo(p, this.damage, this.damageTypeForTurn), AbstractGameAction.AttackEffect.BLUNT_LIGHT));
        }
        addToBot(new ChangeStanceAction("Wrath"));
    }
}
