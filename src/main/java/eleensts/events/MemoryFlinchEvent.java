package eleensts.events;

import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.cards.CardGroup;
import com.megacrit.cardcrawl.cards.DamageInfo;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.dungeons.AbstractDungeon;
import com.megacrit.cardcrawl.events.AbstractImageEvent;
import com.megacrit.cardcrawl.localization.EventStrings;
import com.megacrit.cardcrawl.vfx.cardManip.ShowCardAndObtainEffect;
import eleensts.BasicMod;
import eleensts.cards.eleen.BloodProtectra;
import eleensts.cards.eleen.BloodShell;
import eleensts.cards.eleen.Bloodweave;
import eleensts.cards.eleen.EleenBurnOut;
import eleensts.cards.eleen.EleenConversion;
import eleensts.cards.eleen.EleenDevilKickback;
import eleensts.cards.eleen.EleenRagingStrikes;
import eleensts.cards.eleen.IroncladAssist;
import eleensts.cards.eleen.IroncladOffering;
import eleensts.cards.eleen.Seamrip;
import eleensts.relics.PlushmageConfidence;
import eleensts.relics.PlushmagicProgenitor;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class MemoryFlinchEvent extends AbstractImageEvent {
    public static final String ID = BasicMod.makeID("MemoryFlinch");
    private static final EventStrings eventStrings = CardCrawlGame.languagePack.getEventString(ID);
    public static final String NAME = eventStrings.NAME;
    public static final String[] DESCRIPTIONS = eventStrings.DESCRIPTIONS;
    public static final String[] OPTIONS = eventStrings.OPTIONS;

    private static final int DAMAGE_AMT = 5;
    private static final int MAX_HP_LOSS = 5;
    private static final int TRANSFORM_COUNT = 3;

    private int screenNum = 0;

    public MemoryFlinchEvent() {
        super(NAME, DESCRIPTIONS[0], "images/events/mindBloom.jpg");

        boolean hasStarterRelic = AbstractDungeon.player.hasRelic(PlushmagicProgenitor.ID);

        // Option 0: Embrace Mania
        this.imageEventText.setDialogOption(OPTIONS[0]);
        // Option 1: Repress (locked if starter relic is missing/already upgraded)
        if (hasStarterRelic) {
            this.imageEventText.setDialogOption(OPTIONS[1], new PlushmageConfidence());
        } else {
            this.imageEventText.setDialogOption(OPTIONS[4], true);
        }
        // Option 2: Claw at herself
        this.imageEventText.setDialogOption(OPTIONS[2]);
    }

    @Override
    protected void buttonEffect(int buttonPressed) {
        if (screenNum == 0) {
            switch (buttonPressed) {
                case 0: // Embrace Mania: 5 damage, transform 3 random cards then upgrade them
                    AbstractDungeon.player.damage(new DamageInfo(null, DAMAGE_AMT, DamageInfo.DamageType.HP_LOSS));
                    transformAndUpgradeRandomCards(TRANSFORM_COUNT);
                    this.imageEventText.updateBodyText(DESCRIPTIONS[1]);
                    break;
                case 1: // Repress: 5 damage, upgrade starting relic
                    AbstractDungeon.player.damage(new DamageInfo(null, DAMAGE_AMT, DamageInfo.DamageType.HP_LOSS));
                    AbstractDungeon.bossRelicPool.remove(PlushmageConfidence.ID);
                    new PlushmageConfidence().obtain();
                    this.imageEventText.updateBodyText(DESCRIPTIONS[2]);
                    break;
                case 2: // Claw at herself: -5 Max HP, gain a random upgraded Blood-cost card
                    AbstractDungeon.player.decreaseMaxHealth(MAX_HP_LOSS);
                    AbstractCard bloodCard = getRandomBloodCard();
                    bloodCard.upgrade();
                    AbstractDungeon.effectList.add(new ShowCardAndObtainEffect(
                            bloodCard, Settings.WIDTH / 2.0f, Settings.HEIGHT / 2.0f));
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

    private void transformAndUpgradeRandomCards(int count) {
        CardGroup purgeable = AbstractDungeon.player.masterDeck.getPurgeableCards();
        List<AbstractCard> candidates = new ArrayList<>(purgeable.group);
        Collections.shuffle(candidates, new Random(AbstractDungeon.miscRng.randomLong()));

        int toTransform = Math.min(count, candidates.size());
        for (int i = 0; i < toTransform; i++) {
            AbstractCard target = candidates.get(i);
            AbstractDungeon.player.masterDeck.removeCard(target);
            AbstractDungeon.transformCard(target, true, AbstractDungeon.miscRng);
            AbstractCard transformed = AbstractDungeon.getTransformedCard();
            if (transformed != null) {
                float xOffset = (i - (toTransform - 1) / 2.0f) * (240.0f * Settings.scale);
                AbstractDungeon.effectList.add(new ShowCardAndObtainEffect(
                        transformed, Settings.WIDTH / 2.0f + xOffset, Settings.HEIGHT / 2.0f));
            }
        }
    }

    private AbstractCard getRandomBloodCard() {
        List<AbstractCard> bloodCards = new ArrayList<>();
        bloodCards.add(new BloodProtectra());
        bloodCards.add(new BloodShell());
        bloodCards.add(new Bloodweave());
        bloodCards.add(new EleenBurnOut());
        bloodCards.add(new EleenConversion());
        bloodCards.add(new EleenDevilKickback());
        bloodCards.add(new EleenRagingStrikes());
        bloodCards.add(new IroncladAssist());
        bloodCards.add(new IroncladOffering());
        bloodCards.add(new Seamrip());

        return bloodCards.get(AbstractDungeon.miscRng.random(bloodCards.size() - 1));
    }
}
