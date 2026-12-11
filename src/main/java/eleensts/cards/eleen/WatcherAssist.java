package eleensts.cards.eleen;

import com.megacrit.cardcrawl.actions.common.GainBlockAction;
import com.megacrit.cardcrawl.actions.common.MakeTempCardInDiscardAction;
import com.megacrit.cardcrawl.actions.common.MakeTempCardInDrawPileAction;
import com.megacrit.cardcrawl.cards.tempCards.Miracle;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.cards.AssistCard;
import eleensts.character.Eleen;

public class WatcherAssist extends AssistCard {
    public static final String ID = makeID("WatcherAssist");

    public WatcherAssist() {
        // ID, Cost, Type, Rarity, Target, Color, Explicit Art
        super(ID, 1, CardType.SKILL, CardRarity.RARE, CardTarget.SELF, Eleen.Meta.CARD_COLOR, "EleenWatcherAssist.png");

        // Block per card in hand: 2 base, +1 on upgrade (3)
        setBlock(2, 1);

        // This card exhausts after use
        setExhaust(true);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        // Calculate the block based on the current hand size
        // Note: use() is called after the card is moved from hand,
        // so p.hand.size() correctly excludes this card.
        int count = p.hand.size();

        if (count > 0) {
            addToBot(new GainBlockAction(p, p, count * block));
        }

        // Upgrade effect: Generate Miracles for future energy manipulation
        if (upgraded) {
            addToBot(new MakeTempCardInDrawPileAction(new Miracle(), 1, true, true));
            addToBot(new MakeTempCardInDiscardAction(new Miracle(), 1));
        }
    }

    @Override
    public void applyPowers() {
        // Dynamic Block scaling for the UI
        int count = AbstractDungeon.player.hand.size();

        // While sitting in hand, we subtract 1 so it doesn't count itself in the preview
        if (count > 0) count--;

        int origBaseBlock = this.baseBlock;
        this.baseBlock = count * origBaseBlock;
        super.applyPowers();

        // Restore the original base value so it doesn't scale infinitely
        this.baseBlock = origBaseBlock;
        this.isBlockModified = (this.block != this.baseBlock);
    }

    @Override
    public void calculateCardDamage(AbstractMonster mo) {
        int count = AbstractDungeon.player.hand.size();
        if (count > 0) count--;

        int origBaseBlock = this.baseBlock;
        this.baseBlock = count * origBaseBlock;
        super.calculateCardDamage(mo);

        this.baseBlock = origBaseBlock;
        this.isBlockModified = (this.block != this.baseBlock);
    }
}