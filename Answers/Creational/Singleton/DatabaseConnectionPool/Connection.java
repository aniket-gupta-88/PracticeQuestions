public class Connection {
    private final int id;

    public Connection(int id){
        this.id = id;
    }

    public void executeQuery(String query){
        System.out.println("Thread " + Thread.currentThread().getName() +
                " executing " + query + " on Connection ID: " + id);
    }

    public int getId() {
        return id;
    }
}