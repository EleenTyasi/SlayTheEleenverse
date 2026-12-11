package eleensts.events;

import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.events.AbstractImageEvent;
import com.megacrit.cardcrawl.localization.EventStrings;
import com.megacrit.cardcrawl.relics.AbstractRelic;
import com.megacrit.cardcrawl.rewards.RewardItem;
import com.megacrit.cardcrawl.vfx.cardManip.ShowCardAndObtainEffect;
import eleensts.BasicMod;
import eleensts.cards.eleen.DefectAssist;
import eleensts.cards.eleen.DefectGlacier;
import eleensts.cards.eleen.DefectSpark;

import java.util.ArrayList;
import java.util.List;

public class TemporalSightingEvent extends AbstractImageEvent {
    public static final String ID = BasicMod.makeID("TemporalSighting");
    private static final EventStrings eventStrings = CardCrawlGame.languagePack.getEventString(ID);
    public static final String NAME = eventStrings.NAME;
    public static final String[] DESCRIPTIONS = eventStrings.DESCRIPTIONS;
    public static final String[] OPTIONS = eventStrings.OPTIONS;

    private int screenNum = 0;

    public TemporalSightingEvent() {
        super(NAME, DESCRIPTIONS[0], "images/events/sensoryStone.jpg");

        this.noCardsInRewards = true;

        // Option 0: Potion
        this.imageEventText.setDialogOption(OPTIONS[0]);
        // Option 1: Orb Slot + way to make an Orb
        this.imageEventText.setDialogOption(OPTIONS[1]);
        // Option 2: Random non-boss Relic
        this.imageEventText.setDialogOption(OPTIONS[2]);
    }

    @Override
    protected void buttonEffect(int buttonPressed) {
        if (screenNum == 0) {
            switch (buttonPressed) {
                case 0: // Potion: Gain a random potion
                    AbstractDungeon.getCurrRoom().rewards.clear();
                    AbstractDungeon.getCurrRoom().rewards.add(new RewardItem(AbstractDungeon.returnRandomPotion()));
                    AbstractDungeon.combatRewardScreen.open();
                    this.imageEventText.updateBodyText(DESCRIPTIONS[1]);
                    break;
                case 1: // Orb Slot: +1 permanent Orb Slot and a random Orb-channeling card
                    AbstractDungeon.player.masterMaxOrbs += 1;
                    AbstractCard orbCard = getRandomOrbCard();
                    AbstractDungeon.effectList.add(new ShowCardAndObtainEffect(
                            orbCard, Settings.WIDTH / 2.0f, Settings.HEIGHT / 2.0f));
                    this.imageEventText.updateBodyText(DESCRIPTIONS[2]);
                    break;
                case 2: // Relic: Gain a random non-boss relic
                    AbstractRelic relic = AbstractDungeon.returnRandomScreenlessRelic(
                            AbstractDungeon.returnRandomRelicTier());
                    AbstractDungeon.getCurrRoom().spawnRelicAndObtain(
                            Settings.WIDTH / 2.0f, Settings.HEIGHT / 2.0f, relic);
                    this.imageEventText.updateBodyText(DESCRIPTIONS[3]);
                    break;
                default:
                    break;
            }
            screenNum = 1;
            this.imageEventText.updateDialogOption(0, OPTIONS[3]);
            this.imageEventText.clearRemainingOptions();
        } else {
            openMap();
        }
    }

    private AbstractCard getRandomOrbCard() {
        List<AbstractCard> orbCards = new ArrayList<>();
        orbCards.add(new DefectSpark());
        orbCards.add(new DefectGlacier());
        orbCards.add(new DefectAssist());

        return orbCards.get(AbstractDungeon.miscRng.random(orbCards.size() - 1));
    }
}
