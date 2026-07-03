public class Light extends Device {
    public Light(String id, HomeHub hub) { super(id, hub); }
    @Override
    public void receiveCommand(String command) {
        System.out.println("   -> [Light " + id + "] Executed: " + command);
    }
}