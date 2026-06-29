public class Main {
    public static void main(String[] args) {
        // 1. Player 1 creates a Warrior from the base template
        Character playerOneWarrior = CharacterRegistry.getCharacter("WARRIOR");
        playerOneWarrior.setName("Conan");
        playerOneWarrior.getAppearance().setHairColor("Midnight Black");
        playerOneWarrior.setPet("Dire Wolf");

        // 2. Player 2 creates another Warrior from the same template
        Character playerTwoWarrior = CharacterRegistry.getCharacter("WARRIOR");
        playerTwoWarrior.setName("Thorin");
        // Upgrade Player 2's weapon exclusively
        playerTwoWarrior.getWeapons().get(0).setName("Mythril Greatsword");

        // 3. Output results to confirm that changes to the clones do not affect each other
        System.out.println("\n--- Verification of Independent Clone Modifications ---");
        System.out.println("Player 1 -> " + playerOneWarrior);
        System.out.println("Player 2 -> " + playerTwoWarrior);

        // 4. Verify that the baseline registry template remained completely untouched
        Character referenceTemplate = CharacterRegistry.getCharacter("WARRIOR");
        System.out.println("Template -> " + referenceTemplate);
    }
}