package eleensts.cards;

import basemod.BaseMod;
import basemod.abstracts.CustomCard;
import basemod.abstracts.DynamicVariable;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.megacrit.cardcrawl.cards.AbstractCard;
import com.megacrit.cardcrawl.core.CardCrawlGame;
import com.megacrit.cardcrawl.core.Settings;
import com.megacrit.cardcrawl.localization.CardStrings;
import com.megacrit.cardcrawl.monsters.AbstractMonster;
import eleensts.BasicMod;
import eleensts.character.Bonnie;
import eleensts.character.Eleen;
import eleensts.character.Melba;
import eleensts.character.Ricky;
import eleensts.util.TriFunction;

import java.util.HashMap;
import java.util.Map;

import static eleensts.util.GeneralUtils.removePrefix;
import static eleensts.util.TextureLoader.getCardTextureString;

public abstract class CardUTIL extends CustomCard {
    final private static Map<String, DynamicVariable> customVars = new HashMap<>();

    protected CardStrings cardStrings;
    protected String originalName;

    protected boolean upgradesDescription;
    protected int baseCost;
    protected boolean upgradeCost;
    protected int costUpgrade;
    protected boolean upgradeDamage;
    protected boolean upgradeBlock;
    protected boolean upgradeMagic;
    protected int damageUpgrade;
    protected int blockUpgrade;
    protected int magicUpgrade;
    protected boolean baseExhaust = false;
    protected boolean upgExhaust = false;
    protected boolean baseEthereal = false;
    protected boolean upgEthereal = false;
    protected boolean baseInnate = false;
    protected boolean upgInnate = false;
    protected boolean baseRetain = false;
    protected boolean upgRetain = false;

    final protected Map<String, LocalVarInfo> cardVariables = new HashMap<>();

    public CardUTIL(String ID, int cost, CardType type, CardRarity rarity, CardTarget target, CardColor color) {
        this(ID, cost, type, rarity, target, color, null);
    }

    public CardUTIL(String ID, int cost, CardType type, CardRarity rarity, CardTarget target, CardColor color, String explicitArt) {
        super(ID, getName(ID), getArtPath(ID, explicitArt, type, color), cost, getInitialDescription(ID), type, color, rarity, target);

        this.cardStrings = CardCrawlGame.languagePack.getCardStrings(ID);
        this.originalName = cardStrings.NAME;
        this.baseCost = cost;
        this.upgradesDescription = cardStrings.UPGRADE_DESCRIPTION != null;

        this.upgradeCost = false;
        this.upgradeDamage = false;
        this.upgradeBlock = false;
        this.upgradeMagic = false;
        this.costUpgrade = cost;
        this.damageUpgrade = 0;
        this.blockUpgrade = 0;
        this.magicUpgrade = 0;
    }

    /**
     * Resolve the art path, checking the character's dedicated card art folder first
     * before falling back to shared art or the default placeholder.
     */
    private static String getArtPath(String ID, String explicitArt, CardType type, CardColor color) {
        String fileName = (explicitArt != null && !explicitArt.isEmpty())
                ? explicitArt.replace(".png", "")
                : removePrefix(ID);

        String characterFolder = resolveCharacterFolder(color);
        String path = getCardTextureString(characterFolder, fileName, type);

        if (Gdx.files.internal(path).exists()) {
            return path;
        }

        BasicMod.logger.warn("Card art not found at: " + path + ". Defaulting to placeholder.");
        return getCardTextureString("default", type);
    }

    private static String resolveCharacterFolder(CardColor color) {
        if (color == Eleen.Meta.CARD_COLOR) return "eleen";
        if (color == Bonnie.Meta.CARD_COLOR) return "bonnie";
        if (color == Ricky.Meta.CARD_COLOR) return "ricky";
        if (color == Melba.Meta.CARD_COLOR) return "melba";
        return null;
    }

    // --- Utility Setters ---

    protected static String makeID(String name) { return BasicMod.makeID(name); }

    private static String getName(String ID) {
        return CardCrawlGame.languagePack.getCardStrings(ID).NAME;
    }

    private static String getInitialDescription(String ID) {
        return CardCrawlGame.languagePack.getCardStrings(ID).DESCRIPTION;
    }

    protected final void setDamage(int damage) { this.setDamage(damage, 0); }
    protected final void setDamage(int damage, int damageUpgrade) {
        this.baseDamage = this.damage = damage;
        if (damageUpgrade != 0) {
            this.upgradeDamage = true;
            this.damageUpgrade = damageUpgrade;
        }
    }

    protected final void setBlock(int block) { this.setBlock(block, 0); }
    protected final void setBlock(int block, int blockUpgrade) {
        this.baseBlock = this.block = block;
        if (blockUpgrade != 0) {
            this.upgradeBlock = true;
            this.blockUpgrade = blockUpgrade;
        }
    }

    protected final void setMagic(int magic) { this.setMagic(magic, 0); }
    protected final void setMagic(int magic, int magicUpgrade) {
        this.baseMagicNumber = this.magicNumber = magic;
        if (magicUpgrade != 0) {
            this.upgradeMagic = true;
            this.magicUpgrade = magicUpgrade;
        }
    }

    protected final void setCostUpgrade(int costUpgrade) {
        this.costUpgrade = costUpgrade;
        this.upgradeCost = true;
    }

    protected final void setExhaust(boolean exhaust) { this.setExhaust(exhaust, exhaust); }
    protected final void setEthereal(boolean ethereal) { this.setEthereal(ethereal, ethereal); }
    protected final void setInnate(boolean innate) {this.setInnate(innate, innate); }
    protected final void setSelfRetain(boolean retain) {this.setSelfRetain(retain, retain); }

    protected final void setExhaust(boolean baseExhaust, boolean upgExhaust) {
        this.baseExhaust = baseExhaust;
        this.upgExhaust = upgExhaust;
        this.exhaust = baseExhaust;
    }
    protected final void setEthereal(boolean baseEthereal, boolean upgEthereal) {
        this.baseEthereal = baseEthereal;
        this.upgEthereal = upgEthereal;
        this.isEthereal = baseEthereal;
    }
    protected void setInnate(boolean baseInnate, boolean upgInnate) {
        this.baseInnate = baseInnate;
        this.upgInnate = upgInnate;
        this.isInnate = baseInnate;
    }
    protected void setSelfRetain(boolean baseRetain, boolean upgRetain) {
        this.baseRetain = baseRetain;
        this.upgRetain = upgRetain;
        this.selfRetain = baseRetain;
    }

    protected final void setCustomVar(String key, int base) {
        this.setCustomVar(key, base, 0);
    }
    protected final void setCustomVar(String key, int base, int upgrade) {
        setCustomVarValue(key, base, upgrade);
        registerVar(key);
    }

    protected enum VariableType { DAMAGE, BLOCK, MAGIC }

    protected final void setCustomVar(String key, VariableType type, int base) {
        setCustomVar(key, type, base, 0);
    }
    protected final void setCustomVar(String key, VariableType type, int base, int upgrade) {
        setCustomVarValue(key, base, upgrade);
        switch (type) {
            case DAMAGE: calculateVarAsDamage(key); break;
            case BLOCK: calculateVarAsBlock(key); break;
        }
        registerVar(key);
    }

    private void registerVar(String key) {
        if (!customVars.containsKey(key)) {
            QuickDynamicVariable var = new QuickDynamicVariable(key);
            customVars.put(key, var);
            BaseMod.addDynamicVariable(var);
        }
    }

    private void setCustomVarValue(String key, int base, int upg) {
        cardVariables.compute(key, (k, old) -> {
            if (old == null) return new LocalVarInfo(base, upg);
            else { old.base = base; old.upgrade = upg; return old; }
        });
    }

    @Override
    public void applyPowers() {
        super.applyPowers();
        for (LocalVarInfo var : cardVariables.values()) {
            var.value = var.calculation.apply(this, null, var.base);
        }
    }

    @Override
    public void calculateCardDamage(AbstractMonster mo) {
        super.calculateCardDamage(mo);
        for (LocalVarInfo var : cardVariables.values()) {
            var.value = var.calculation.apply(this, mo, var.base);
        }
    }

    @Override
    public void resetAttributes() {
        super.resetAttributes();
        for (LocalVarInfo var : cardVariables.values()) {
            var.value = var.base;
        }
    }

    protected void calculateVarAsDamage(String key) {
        setVarCalculation(key, (c, m, base) -> {
            boolean wasMultiDamage = c.isMultiDamage;
            c.isMultiDamage = false;
            int origBase = c.baseDamage, origVal = c.damage;
            c.baseDamage = base;
            if (m != null) c.calculateCardDamage(m);
            else c.applyPowers();
            c.baseDamage = origBase;
            c.isMultiDamage = wasMultiDamage;
            int result = c.damage;
            c.damage = origVal;
            return result;
        });
    }

    protected void calculateVarAsBlock(String key) {
        setVarCalculation(key, (c, m, base) -> {
            int origBase = c.baseBlock, origVal = c.block;
            c.baseBlock = base;
            if (m != null) c.calculateCardDamage(m);
            else c.applyPowers();
            c.baseBlock = origBase;
            int result = c.block;
            c.block = origVal;
            return result;
        });
    }

    protected void setVarCalculation(String key, TriFunction<CardUTIL, AbstractMonster, Integer, Integer> calculation) {
        cardVariables.get(key).calculation = calculation;
    }

    @Override
    public AbstractCard makeStatEquivalentCopy() {
        AbstractCard candidate = super.makeStatEquivalentCopy();
        if (candidate instanceof CardUTIL) {
            CardUTIL card = (CardUTIL) candidate;
            card.rawDescription = this.rawDescription;
            card.upgradesDescription = this.upgradesDescription;
            card.baseCost = this.baseCost;
            card.upgradeCost = this.upgradeCost;
            card.upgradeDamage = this.upgradeDamage;
            card.upgradeBlock = this.upgradeBlock;
            card.upgradeMagic = this.upgradeMagic;
            card.costUpgrade = this.costUpgrade;
            card.damageUpgrade = this.damageUpgrade;
            card.blockUpgrade = this.blockUpgrade;
            card.magicUpgrade = this.magicUpgrade;
            card.baseExhaust = this.baseExhaust;
            card.upgExhaust = this.upgExhaust;
            card.baseEthereal = this.baseEthereal;
            card.upgEthereal = this.upgEthereal;
            card.baseInnate = this.baseInnate;
            card.upgInnate = this.upgInnate;
            card.baseRetain = this.baseRetain;
            card.upgRetain = this.upgRetain;

            for (Map.Entry<String, LocalVarInfo> varEntry : cardVariables.entrySet()) {
                LocalVarInfo current = varEntry.getValue();
                card.setCustomVar(varEntry.getKey(), current.base, current.upgrade);
                LocalVarInfo target = card.getCustomVar(varEntry.getKey());
                target.value = current.value;
                target.upgraded = current.upgraded;
                target.calculation = current.calculation;
            }
        }
        return candidate;
    }

    @Override
    public void upgrade() {
        if (!upgraded) {
            this.upgradeName();
            if (this.upgradesDescription) {
                if (cardStrings.UPGRADE_DESCRIPTION == null) {
                    BasicMod.logger.error("Card " + cardID + " upgrades description and has null upgrade description.");
                } else {
                    this.rawDescription = cardStrings.UPGRADE_DESCRIPTION;
                }
            }
            if (upgradeCost) {
                upgradeBaseCost(costUpgrade);
            }
            if (upgradeDamage) this.upgradeDamage(damageUpgrade);
            if (upgradeBlock) this.upgradeBlock(blockUpgrade);
            if (upgradeMagic) this.upgradeMagicNumber(magicUpgrade);
            for (LocalVarInfo var : cardVariables.values()) {
                upgradeCustomVar(var);
            }
            if (baseExhaust ^ upgExhaust) this.exhaust = upgExhaust;
            if (baseInnate ^ upgInnate) this.isInnate = upgInnate;
            if (baseEthereal ^ upgEthereal) this.isEthereal = upgEthereal;
            if (baseRetain ^ upgRetain) this.selfRetain = upgRetain;
            this.initializeDescription();
        }
    }

    private static class QuickDynamicVariable extends DynamicVariable {
        final String localKey, key;

        public QuickDynamicVariable(String key) {
            this.localKey = key;
            this.key = makeID(key);
        }

        @Override public String key() { return key; }
        @Override public void setIsModified(AbstractCard c, boolean v) {
            if (c instanceof CardUTIL) {
                LocalVarInfo var = ((CardUTIL) c).getCustomVar(localKey);
                if (var != null) var.forceModified = v;
            }
        }
        @Override public boolean isModified(AbstractCard c) {
            if (c instanceof CardUTIL) {
                return ((CardUTIL) c).isCustomVarModified(localKey);
            }
            return false;
        }
        @Override public int value(AbstractCard c) {
            return c instanceof CardUTIL ? ((CardUTIL) c).customVar(localKey) : 0;
        }
        @Override public int baseValue(AbstractCard c) {
            return c instanceof CardUTIL ? ((CardUTIL) c).customVarBase(localKey) : 0;
        }
        @Override public boolean upgraded(AbstractCard c) {
            return c instanceof CardUTIL && ((CardUTIL) c).customVarUpgraded(localKey);
        }

        @Override
        public Color getNormalColor() { return Settings.CREAM_COLOR; }
        @Override
        public Color getUpgradedColor() { return Settings.GREEN_TEXT_COLOR; }
        @Override
        public Color getIncreasedValueColor() { return Settings.GREEN_TEXT_COLOR; }
        @Override
        public Color getDecreasedValueColor() { return Settings.RED_TEXT_COLOR; }
    }

    protected static class LocalVarInfo {
        int base, value, upgrade;
        boolean upgraded = false;
        boolean forceModified = false;
        TriFunction<CardUTIL, AbstractMonster, Integer, Integer> calculation = LocalVarInfo::noCalc;

        public LocalVarInfo(int base, int upgrade) {
            this.base = this.value = base;
            this.upgrade = upgrade;
        }
        private static int noCalc(CardUTIL c, AbstractMonster m, int base) { return base; }
        public boolean isModified() { return forceModified || base != value; }
    }

    private LocalVarInfo getCustomVar(String key) { return cardVariables.get(key); }

    public boolean isCustomVarModified(String key) {
        LocalVarInfo var = cardVariables.get(key);
        return var != null && var.isModified();
    }

    public int customVar(String key) {
        LocalVarInfo var = cardVariables.get(key);
        return var == null ? -1 : var.value;
    }

    public int customVarBase(String key) {
        LocalVarInfo var = cardVariables.get(key);
        return var == null ? -1 : var.base;
    }

    public boolean customVarUpgraded(String key) {
        LocalVarInfo var = cardVariables.get(key);
        return var != null && var.upgraded;
    }

    protected void upgradeCustomVar(LocalVarInfo var) {
        if (var.upgrade != 0) {
            var.base += var.upgrade;
            var.value = var.base;
            var.upgraded = true;
        }
    }
}