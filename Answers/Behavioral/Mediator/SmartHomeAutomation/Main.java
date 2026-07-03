public class Main {
    public static void main(String[] args) {
        // 1. Initialize the Central Coordinator
        SmartHomeHub hub = new SmartHomeHub();

        // 2. Instantiate and Register components to the hub
        Device light = new Light("HALLWAY_LIGHT", hub);
        Device securityCam = new Light("SECURITY_CAM", hub); // Reusing Light as mock proxy
        Device ac = new AC("LIVING_ROOM_AC", hub);
        Device lock = new DoorLock("FRONT_DOOR_LOCK", hub);
        Device siren = new Light("ALARM_SIREN", hub);

        hub.registerDevice(light);
        hub.registerDevice(securityCam);
        hub.registerDevice(ac);
        hub.registerDevice(lock);
        hub.registerDevice(siren);

        // 3. Simulate Environment Interactions
        // Trigger Motion Sensor Event
        light.triggerEvent("MOTION_DETECTED");

        // Trigger Emergency Smoke Detector Event
        ac.triggerEvent("SMOKE_DETECTED");
    }
}