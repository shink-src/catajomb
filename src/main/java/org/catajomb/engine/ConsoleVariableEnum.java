package org.catajomb.engine;

import java.util.List;

public class ConsoleVariableEnum extends ConsoleVariable {
    public record EnumItem(String itemNameInMenu, String itemNameInConfig, String itemNameInConfigAlt) {
    }

    private final List<EnumItem> items;
    private int itemIndex;
    private final int defaultItemIndex;

    public ConsoleVariableEnum(String nameInMenu, String nameInConfigFile, List<EnumItem> items, int defaultItemIndex) {
        super(nameInMenu, nameInConfigFile);
        this.items = List.copyOf(items);
        this.itemIndex = defaultItemIndex;
        this.defaultItemIndex = defaultItemIndex;
    }

    @Override
    public String serialize() {
        return items.get(itemIndex).itemNameInConfig();
    }

    @Override
    public void deserialize(String str) {
        for (int i = 0; i < items.size(); i++) {
            EnumItem item = items.get(i);
            if (item.itemNameInConfig().equals(str) || (!item.itemNameInConfigAlt().isEmpty() && item.itemNameInConfigAlt().equals(str))) {
                itemIndex = i;
                return;
            }
        }
    }

    @Override
    public void setToDefault() {
        itemIndex = defaultItemIndex;
    }

    public int getItemIndex() {
        return itemIndex;
    }

    public void setItemIndex(int index) {
        if (index >= 0 && index < items.size()) {
            itemIndex = index;
        }
    }

    public void next() {
        itemIndex++;
        if (itemIndex >= items.size()) {
            itemIndex = 0;
        }
    }

    public String getValueInMenu() {
        return items.get(itemIndex).itemNameInMenu();
    }
}
