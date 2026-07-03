public class DeleteCommand implements Command{

    private final TextEditor editor;
    private final int startPosition;
    private final int length;
    private String textDeleted;

    public DeleteCommand(TextEditor editor, int startPosition, int length){
        this.editor = editor;
        this.startPosition = startPosition;
        this.length = length;
    }

    @Override
    public void execute(){
        this.textDeleted = editor.getTextRange(startPosition, length);
        editor.delete(startPosition, length);
    }

    @Override
    public void undo(){
        editor.insert(startPosition, textDeleted);
    }

}