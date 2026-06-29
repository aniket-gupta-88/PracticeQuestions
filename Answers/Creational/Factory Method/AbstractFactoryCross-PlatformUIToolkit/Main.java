// File name: Main.java

interface UIFactory {
    Button createButton();
    Checkbox createCheckbox();
    TextBox createTextBox();
}

class UIFactoryProvider {
    public static UIFactory getFactory(String platform) {
        if (platform == null) {
            throw new IllegalArgumentException("Platform context setup parameter cannot be null.");
        }

        return switch (platform.toUpperCase()) {
            case "WINDOWS" -> new WindowsFactory();
            case "MAC" -> new MacFactory();
            case "LINUX" -> new LinuxFactory();
            default -> throw new IllegalArgumentException("System Initialization Error: Unrecognized OS context profile [" + platform + "]");
        };
    }
}

public class Main {
    public static void main(String[] args) {
        String targetedPlatform = "WINDOWS";

        UIFactory dynamicKit = UIFactoryProvider.getFactory(targetedPlatform);

        Button runBtn = dynamicKit.createButton();
        Checkbox policyCheck = dynamicKit.createCheckbox();
        TextBox nameInput = dynamicKit.createTextBox();

        System.out.println("--- Bootstrapping Application Screen Layout ---");
        runBtn.render();
        policyCheck.render();
        nameInput.render();

        System.out.println("\n--- Triggering User View Interactions ---");
        runBtn.click();
        policyCheck.check();
        nameInput.setText("Software Architect");
    }
}