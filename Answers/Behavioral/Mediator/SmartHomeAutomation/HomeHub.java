public interface HomeHub {
    void registerDevice(Device device);
    void handleEvent(String senderId, String eventType);
}