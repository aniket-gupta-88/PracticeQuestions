import java.util.List;

final class GameSave {
    private final int health;
    private final int mana;
    private final int level;
    private final String position;
    private final List<String> inventorySnapshot;

    GameSave(int health, int mana, int level, String position, List<String> inventory){
        this.health = health;
        this.mana = mana;
        this.level = level;
        this.position = position;
        this.inventorySnapshot = List.copyOf(inventory);
    }

    public int getHealth() {
        return health;
    }

    public int getLevel() {
        return level;
    }

    public int getMana() {
        return mana;
    }

    public List<String> getInventorySnapshot() {
        return inventorySnapshot;
    }

    public String getPosition() {
        return position;
    }
}