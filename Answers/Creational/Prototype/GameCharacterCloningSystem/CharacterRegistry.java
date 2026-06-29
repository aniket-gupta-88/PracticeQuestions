import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;

public class CharacterRegistry {
    private static final Map<String, Character> templates = new HashMap<>();

    static {
        loadTemplates();
    }

    private static void loadTemplates() {
        System.out.println("[Registry] Initializing base archetypes from system database storage...");

        // 1. Setup Base Warrior Template
        Character warrior = new Character("W-01", "Warrior", 1, 150, 20,
                new ArrayList<>(List.of(new Weapon("Rusty Iron Sword", 15))),
                new ArrayList<>(List.of(new Armor("Bronze Chestplate", 25))),
                new ArrayList<>(List.of(new Skill("Slash"), new Skill("Taunt"))),
                new Appearance("Brown", "Fair", "Heavy Plate Mail"), "None");

        // 2. Setup Base Mage Template
        Character mage = new Character("M-01", "Mage", 1, 80, 200,
                new ArrayList<>(List.of(new Weapon("Apprentice Wooden Staff", 25))),
                new ArrayList<>(List.of(new Armor("Cloth Robe", 5))),
                new ArrayList<>(List.of(new Skill("Fireball"), new Skill("Mana Shield"))),
                new Appearance("Silver", "Pale", "Wizard Vestments"), "Owl");

        templates.put("WARRIOR", warrior);
        templates.put("MAGE", mage);
    }

    // Returns a completely detached deep copy
    public static Character getCharacter(String roleType) {
        Character base = templates.get(roleType.toUpperCase());
        if (base == null) {
            throw new IllegalArgumentException("Creation Error: Class template archetype not found.");
        }
        return base.deepClone(); // Safely return a copy, keeping the original intact
    }
}