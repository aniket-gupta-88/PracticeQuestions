// Entities.java
public class Entities {
    // This can stay empty, it just hosts our file identity
}

//public
class Weapon {
    private String name;
    private int damage;

    public Weapon(String name, int damage){
        this.name = name;
        this.damage = damage;
    }

    public Weapon(Weapon other){
        this.name = other.name;
        this.damage = other.damage;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString(){
        return name + " (Dmg: " + damage + ")";
    }
}

// Armor.java
//public
class Armor {
    private String name;
    private int defense;

    public Armor(String name, int defense) {
        this.name = name;
        this.defense = defense;
    }
    public Armor(Armor other) {
        this.name = other.name;
        this.defense = other.defense;
    }
    @Override public String toString() { return name + " (Def: " + defense + ")"; }
}

// Skill.java
//public
class Skill {
    private String name;

    public Skill(String name) { this.name = name; }
    public Skill(Skill other) { this.name = other.name; }
    @Override public String toString() { return name; }
}

// Appearance.java
//public
class Appearance {
    private String hairColor;
    private String skinColor;
    private String outfit;

    public Appearance(String hairColor, String skinColor, String outfit) {
        this.hairColor = hairColor;
        this.skinColor = skinColor;
        this.outfit = outfit;
    }
    public Appearance(Appearance other) {
        this.hairColor = other.hairColor;
        this.skinColor = other.skinColor;
        this.outfit = other.outfit;
    }
    public void setHairColor(String hairColor) { this.hairColor = hairColor; }
    @Override public String toString() { return "Hair: " + hairColor + ", Outfit: " + outfit; }
}