public class InsertCommand implements Command {
    private final TextEditor editor;
    private final String textInserted;
    private final int startPosition;

    public InsertCommand(TextEditor editor, int startPosition, String text) {
        this.editor = editor;
        this.startPosition = startPosition;
        this.textInserted = text;
    }

    @Override
    public void execute() {
        editor.insert(startPosition, textInserted);
    }

    @Override
    public void undo() {
        // Reverse of insertion is deleting the exact length of inserted text
        editor.delete(startPosition, textInserted.length());
    }
}