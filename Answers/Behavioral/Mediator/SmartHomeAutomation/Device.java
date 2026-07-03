public abstract class Device {
    protected final String id;
    protected final HomeHub hub;

    protected Device(String id, HomeHub hub){
        this.id = id;
        this.hub = hub;
    }

    public String getId() { return id; }

    public void triggerEvent(String eventType){
        System.out.println(String.format("\n [%s] Emitted event: '%s'", id, eventType));
        hub.handleEvent(this.id, eventType);
    }

    public abstract void receiveCommand(String command);
}