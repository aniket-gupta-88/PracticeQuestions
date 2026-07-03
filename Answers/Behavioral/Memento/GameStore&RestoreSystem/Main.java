public class Main {
    public static void main(String[] args) {
        // 1. Setup entities
        Player hero = new Player(100, 50, 1, "Starting Village");
        SaveManager cloudSaves = new SaveManager();

        hero.collectItem("Rusty Dagger");
        hero.collectItem("Health Potion");
        System.out.println("Initial State: " + hero);

        // 2. Perform Save Point Alpha
        cloudSaves.storeSave("Slot_1", hero.saveProgress());

        System.out.println("\n--- Hero progresses, explores, and alters states ---");
        hero.moveTo("Dangerous Dungeon Core");
        hero.advanceLevel();
        hero.collectItem("Excalibur Sword");
        System.out.println("Advanced State: " + hero);

        // Perform Save Point Beta
        cloudSaves.storeSave("Slot_2", hero.saveProgress());

        System.out.println("\n--- Hero undergoes catastrophic failure ---");
        hero.moveTo("Lava Pit Trap");
        hero.collectItem("Burnt Ashes");
        System.out.println("Corrupted Dead State: " + hero);

        System.out.println("\n--- Initiating Checkpoint Reconstruction Pipeline ---");
        // 3. Roll state backward to Save Point Alpha
        hero.loadProgress(cloudSaves.retrieveSave("Slot_1"));
        System.out.println("Recovered State (Slot_1): " + hero);
    }
}