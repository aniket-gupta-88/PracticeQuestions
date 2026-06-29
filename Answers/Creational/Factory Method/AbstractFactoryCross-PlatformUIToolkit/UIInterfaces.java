// File name: UIInterfaces.java

public class UIInterfaces {
    // Hidden placeholder class so the file name matches
}

interface Button {
    void render();
    void click();
}

interface Checkbox {
    void render();
    void check();
    void uncheck();
}

interface TextBox {
    void render();
    void setText(String text);
    void clear();
}