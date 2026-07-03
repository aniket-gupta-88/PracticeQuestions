public class AC extends Device {
    public AC(String id, HomeHub hub) { super(id, hub); }
    @Override
    public void receiveCommand(String command) {
        System.out.println("   -> [AC " + id + "] Executed: " + command);
    }
}