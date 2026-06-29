// File name: LinuxKit.java

public class LinuxKit {} // Placeholder matching the filename

class LinuxFactory implements UIFactory {
    @Override public Button createButton() { return new LinuxButton(); }
    @Override public Checkbox createCheckbox() { return new LinuxCheckbox(); }
    @Override public TextBox createTextBox() { return new LinuxTextBox(); }
}

class LinuxButton implements Button {
    @Override public void render() { System.out.println("[Linux] Rendering GTK flat layout button."); }
    @Override public void click() { System.out.println("[Linux] Emitting X11 window click interrupt."); }
}

class LinuxCheckbox implements Checkbox {
    @Override public void render() { System.out.println("[Linux] Drawing open-source vector check icon."); }
    @Override public void check() { System.out.println("[Linux] Checked state verified."); }
    @Override public void uncheck() { System.out.println("[Linux] Unchecked state verified."); }
}

class LinuxTextBox implements TextBox {
    @Override public void render() { System.out.println("[Linux] Mounting raw terminal-friendly input bounds."); }
    @Override public void setText(String text) { System.out.println("[Linux] Appending character sequence: " + text); }
    @Override public void clear() { System.out.println("[Linux] Text stream flushed."); }
}