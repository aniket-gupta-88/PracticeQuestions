import java.util.ArrayList;
import java.util.List;

public class Character{
    private String characterId;
    private String name;
    private String role;
    private int level;
    private int health;
    private int mana;

    private List<Weapon> weapons;
    private List<Armor> armors;
    private List<Skill> skills;
    private Appearance appearance;
    private String pet;

    public Character(String characterId, String role, int level, int health, int mana,
                     List<Weapon> weapons, List<Armor> armors, List<Skill> skills,
                     Appearance appearance, String pet){
        this.characterId = characterId;
        this.name = "Template";
        this.role = role;
        this.level = level;
        this.health = health;
        this.mana = mana;
        this.weapons = weapons;
        this.armors = armors;
        this.skills = skills;
        this.appearance = appearance;
        this.pet = pet;
    }

    public Character(Character source) {
        this.characterId = source.characterId;
        this.name = source.name;
        this.role = source.role;
        this.level = source.level;
        this.health = source.health;
        this.mana = source.mana;
        this.pet = source.pet;

        // Deep copy nested objects
        this.appearance = new Appearance(source.appearance);

        // Deep copy collection arrays
        this.weapons = new ArrayList<>();
        for (Weapon w : source.weapons) { this.weapons.add(new Weapon(w)); }

        this.armors = new ArrayList<>();
        for (Armor a : source.armors) { this.armors.add(new Armor(a)); }

        this.skills = new ArrayList<>();
        for (Skill s : source.skills) { this.skills.add(new Skill(s)); }
    }

    public Character deepClone(){
        return new Character(this);
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPet(String pet) {
        this.pet = pet;
    }

    public Appearance getAppearance() {
        return appearance;
    }

    public List<Weapon> getWeapons() {
        return weapons;
    }

    @Override
    public String toString() {
        return String.format("\n --- Character [%s] Name: %s, Class: %s, Weapons: %s, Visuals: [%s], Pet: %s",
                characterId, name, role, weapons, appearance, pet);
    }
}