public class TextEditor {
    private final StringBuilder content = new StringBuilder();

    public String getContent(){
        return content.toString();
    }

    public void insert(int position, String text){
        if(position >= 0 && position <= content.length()){
            content.insert(position, text);
        }
    }

    public void delete(int position, int length){
        if(position >= 0 && position + length <= content.length()){
            content.delete(position, position + length);
        }
    }

    public String getTextRange(int position, int length){
        if(position >= 0 && position + length <= content.length()){
            return content.substring(position, position + length);
        }
        return "";
    }
}