// File name: WindowsKit.java

public class WindowsKit {} // Placeholder matching the filename

class WindowsFactory implements UIFactory {
    @Override public Button createButton() { return new WindowsButton(); }
    @Override public Checkbox createCheckbox() { return new WindowsCheckbox(); }
    @Override public TextBox createTextBox() { return new WindowsTextBox(); }
}

class WindowsButton implements Button {
    @Override public void render() { System.out.println("[Windows] Rendering sharp button border."); }
    @Override public void click() { System.out.println("[Windows] Handling native button mouse click."); }
}

class WindowsCheckbox implements Checkbox {
    @Override public void render() { System.out.println("[Windows] Drawing check square."); }
    @Override public void check() { System.out.println("[Windows] Checkbox ticked true."); }
    @Override public void uncheck() { System.out.println("[Windows] Checkbox cleared."); }
}

class WindowsTextBox implements TextBox {
    @Override public void render() { System.out.println("[Windows] Creating clear input text field."); }
    @Override public void setText(String text) { System.out.println("[Windows] Committing buffer: " + text); }
    @Override public void clear() { System.out.println("[Windows] Purging text input field."); }
}