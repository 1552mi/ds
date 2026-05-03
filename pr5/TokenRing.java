import java.util.*;

class TokenRing {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("----- TOKEN RING MUTUAL EXCLUSION -----");

        // Number of nodes
        System.out.print("Enter number of nodes: ");
        int n = sc.nextInt();

        int token = 0;

        // Display ring structure
        System.out.print("\nRing Structure: ");
        for (int i = 0; i < n; i++) {
            System.out.print(i + " -> ");
        }
        System.out.println("0");

        // Sender node
        System.out.print("\nEnter sender node: ");
        int sender = sc.nextInt();

        // Receiver node
        System.out.print("Enter receiver node: ");
        int receiver = sc.nextInt();

        // Data
        System.out.print("Enter data to send: ");
        int data = sc.nextInt();

        // Token passing
        System.out.println("\n--- TOKEN PASSING ---");
        while (token != sender) {
            System.out.println("Token passed to node " + token);
            token = (token + 1) % n;
        }

        System.out.println("Token reached sender node " + sender);

        // Critical Section
        System.out.println("\n--- CRITICAL SECTION ---");
        System.out.println("Node " + sender + " entered Critical Section");
        System.out.println("Node " + sender + " is sending data: " + data);

        // Data forwarding
        System.out.println("\n--- DATA FORWARDING ---");
        int i = (sender + 1) % n;

        while (i != receiver) {
            System.out.println("Data forwarded by node " + i);
            i = (i + 1) % n;
        }

        // Receiver receives data
        System.out.println("Receiver node " + receiver +
                " received data: " + data);

        // Exit Critical Section
        System.out.println("\nNode " + sender + " exited Critical Section");

        // Token released
        token = (sender + 1) % n;
        System.out.println("Token released to node " + token);

        System.out.println("\n----- PROCESS COMPLETED -----");

        sc.close();
    }
}