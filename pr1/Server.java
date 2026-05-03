import java.rmi.*;

public class Server {

    public static void main(String[] args) {
        try {
            ServerImpl obj = new ServerImpl();

            Naming.rebind("rmi://localhost/Server", obj);

            System.out.println("Server started successfully...");
        } catch (Exception e) {
            System.out.println("Server error: " + e);
        }
    }
}
