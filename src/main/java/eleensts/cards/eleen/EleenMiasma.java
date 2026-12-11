package eleensts.cards.eleen;

import com.megacrit.cardcrawl.actions.AbstractGameAction;
import com.megacrit.cardcrawl.actions.common.ApplyPowerAction;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.characters.AbstractPlayer;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import com.megacrit.cardcrawl.powers.PoisonPower;
import eleensts.cards.CardUTIL;
import eleensts.character.Eleen;

public class EleenMiasma extends CardUTIL {
    public static final String ID = makeID("EleenMiasma");

    public EleenMiasma() {
        // ID, Cost, Type, Rarity, Target, Color, Explicit Art
        super(ID, 1, CardType.SKILL, CardRarity.UNCOMMON, CardTarget.ENEMY, Eleen.Meta.CARD_COLOR);

        // Magic: Poison (5 base, +2 on upgrade)
        setMagic(5, 2);

        // Custom Var: Bonus Poison (3 base, +1 on upgrade)
        setCustomVar("BONUS", 3, 1);
    }

    @Override
    public void use(AbstractPlayer p, AbstractMonster m) {
        int totalPoison = magicNumber;

        // Check if Bio was the card played immediately before this
        if (isBioLastPlayed(true)) {
            totalPoison += customVar("BONUS");
        }

        addToBot(new ApplyPowerAction(m, p, new PoisonPower(m, p, totalPoison), totalPoison, AbstractGameAction.AttackEffect.POISON));
    }

    @Override
    public void triggerOnGlowCheck() {
        // Visual indicator for the player: Glow gold if the combo requirement is met
        if (isBioLastPlayed(false)) {
            this.glowColor = AbstractCard.GOLD_BORDER_GLOW_COLOR.cpy();
        } else {
            this.glowColor = AbstractCard.BLUE_BORDER_GLOW_COLOR.cpy();
        }
    }

    /**
     * Checks if "Bio" was the last card played.
     * @param isInUse If true, we are currently inside the use() method (the card is already in the played list).
     */
    private boolean isBioLastPlayed(boolean isInUse) {
        int size = AbstractDungeon.actionManager.cardsPlayedThisTurn.size();
        int targetIndex = isInUse ? size - 2 : size - 1;

        if (targetIndex >= 0) {
            AbstractCard lastCard = AbstractDungeon.actionManager.cardsPlayedThisTurn.get(targetIndex);
            return lastCard.cardID.equals(EleenBio.ID);
        }

        return false;
    }
}