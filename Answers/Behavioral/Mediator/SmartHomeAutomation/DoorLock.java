public class DoorLock extends Device{
    public DoorLock(String id, HomeHub hub) { super(id, hub); }

    @Override
    public void receiveCommand(String command){
        System.out.println("  -> [DoorLock " + id + "] Executed: " + command);
    }
}