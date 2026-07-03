import java.util.HashMap;
import java.util.Map;

public class SmartHomeHub implements HomeHub {
    private final Map<String, Device> devices = new HashMap<>();

    @Override
    public void registerDevice(Device device) {
        devices.put(device.getId(), device);
    }

    @Override
    public void handleEvent(String senderId, String eventType) {
        switch (eventType.toUpperCase()) {
            case "MOTION_DETECTED" -> executeMotionSequence();
            case "SMOKE_DETECTED"  -> executeEmergencySequence();
            default -> System.out.println("[Hub Alert] Unknown event type received from: " + senderId);
        }
    }

    private void executeMotionSequence() {
        System.out.println("🧠 [Hub Logic] Motion Sequence Initiated...");
        sendCommandIfPresent("HALLWAY_LIGHT", "TURN_ON");
        sendCommandIfPresent("SECURITY_CAM", "START_RECORDING");
    }

    private void executeEmergencySequence() {
        System.out.println("🚨 [Hub Logic] EMERGENCY! Smoke Sequence Initiated...");
        sendCommandIfPresent("LIVING_ROOM_AC", "SHUT_DOWN");
        sendCommandIfPresent("FRONT_DOOR_LOCK", "UNLOCK");
        sendCommandIfPresent("ALARM_SIREN", "ACTIVATE");
    }

    private void sendCommandIfPresent(String deviceId, String command) {
        Device target = devices.get(deviceId);
        if (target != null) {
            target.receiveCommand(command);
        }
    }
}