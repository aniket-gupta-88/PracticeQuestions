// File name: MacKit.java

public class MacKit {} // Placeholder matching the filename

class MacFactory implements UIFactory {
    @Override public Button createButton() { return new MacButton(); }
    @Override public Checkbox createCheckbox() { return new MacCheckbox(); }
    @Override public TextBox createTextBox() { return new MacTextBox(); }
}

class MacButton implements Button {
    @Override public void render() { System.out.println("[Mac] Rendering rounded glass button gradient."); }
    @Override public void click() { System.out.println("[Mac] Processing smooth OS animation tap."); }
}

class MacCheckbox implements Checkbox {
    @Override public void render() { System.out.println("[Mac] Rendering circular check radio button."); }
    @Override public void check() { System.out.println("[Mac] State registered as checked."); }
    @Override public void uncheck() { System.out.println("[Mac] State registered as empty."); }
}

class MacTextBox implements TextBox {
    @Override public void render() { System.out.println("[Mac] Rendering high-DPI text input box."); }
    @Override public void setText(String text) { System.out.println("[Mac] Saving text stream: " + text); }
    @Override public void clear() { System.out.println("[Mac] Input field cleared."); }
}