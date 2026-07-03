public class Main {
    public static void main(String[] args) {
        TextEditor editor = new TextEditor();
        CommandManager history = new CommandManager();

        System.out.println("--- Action Pipeline Execution Phase ---");
        // 1. Insert "Hello"
        history.executeCommand(new InsertCommand(editor, 0, "Hello"));
        // 2. Insert " World" at end position 5
        history.executeCommand(new InsertCommand(editor, 5, " World"));
        System.out.println("Current Document Buffer: \"" + editor.getContent() + "\"");

        // 3. Delete "World" (starts at index 6, length 5)
        System.out.println("\n[Action] Executing Delete Command...");
        history.executeCommand(new DeleteCommand(editor, 6, 5));
        System.out.println("Current Document Buffer: \"" + editor.getContent() + "\"");

        System.out.println("\n--- Timeline Operations Phase ---");
        // 4. Trigger Undo operation
        System.out.println("[Undo] Reversing last operation...");
        history.undo();
        System.out.println("Document State: \"" + editor.getContent() + "\"");

        // 5. Trigger second Undo operation
        System.out.println("[Undo] Reversing previous operation...");
        history.undo();
        System.out.println("Document State: \"" + editor.getContent() + "\"");

        // 6. Trigger Redo operation
        System.out.println("[Redo] Re-applying operation...");
        history.redo();
        System.out.println("Final Recovered State: \"" + editor.getContent() + "\"");
    }
}