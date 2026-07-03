import java.util.ArrayList;
import java.util.List;

public class Player {
    private int health;
    private int mana;
    private int level;
    private String position;
    private final List<String> inventory = new ArrayList<>();

    public Player(int health, int mana, int level, String position) {
        this.health = health;
        this.mana = mana;
        this.level = level;
        this.position = position;
    }

    public void collectItem(String item) { inventory.add(item); }
    public void advanceLevel() { this.level++; this.health += 20; }
    public void moveTo(String newPosition) { this.position = newPosition; }

    public GameSave saveProgress(){
        System.out.println("[Player Engine] Exporting current state variables to fresh snapshot...");
        return new GameSave(health, mana, level, position, inventory);
    }

    public void loadProgress(GameSave memento) {
        if (memento == null) return;
        this.health = memento.getHealth();
        this.mana = memento.getMana();
        this.level = memento.getLevel();
        this.position = memento.getPosition();

        this.inventory.clear();
        this.inventory.addAll(memento.getInventorySnapshot());
        System.out.println("🔄 [Player Engine] State successfully rolled back from snapshot.");
    }

    @Override
    public String toString() {
        return String.format("Player Stats -> Level: %d | HP: %d | MP: %d | Pos: %s | Inv: %s",
                level, health, mana, position, inventory);
    }

}