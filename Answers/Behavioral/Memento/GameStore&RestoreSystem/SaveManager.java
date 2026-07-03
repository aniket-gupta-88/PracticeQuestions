import java.util.HashMap;
import java.util.Map;

public class SaveManager {

    private final Map<String, GameSave> saveSlots = new HashMap<>();

    public void storeSave(String slotId, GameSave saveState){
        if(saveState != null){
            saveSlots.put(slotId.toLowerCase(), saveState);
            System.out.println("[Save Manager] Securely vaulted snapshot in slot: " + slotId);
        }
    }

    public GameSave retrieveSave(String slotId){
        String key = slotId.toLowerCase();
        if(!saveSlots.containsKey(key)){
            throw new IllegalArgumentException("Fetch Error: No checkpoint located in slot: " + slotId);
        }
        System.out.println("[Save Manager] Located backup token for slot: " + slotId + ". Transferring out...");
        return saveSlots.get(key);
    }
}