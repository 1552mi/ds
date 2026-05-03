import java.util.Scanner;

public class Bully {
    static boolean active[];
    static int n;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of nodes: ");
        n = sc.nextInt();

        active = new boolean[n + 1];

        // All nodes active
        for (int i = 1; i <= n; i++) {
            active[i] = true;
        }

        System.out.print("Enter failed node: ");
        int failed = sc.nextInt();
        active[failed] = false;

        System.out.print("Enter node that starts election: ");
        int start = sc.nextInt();

        System.out.println("\n--- Election Process Started ---");

        election(start);
    }

    static void election(int start) {

        boolean found = false;

        for (int i = start + 1; i <= n; i++) {

            if (active[i]) {

                System.out.println("Node " + start + " sends ELECTION to Node " + i);
                System.out.println("Node " + i + " responds OK to Node " + start);

                found = true;

                election(i);
                return;
            }
        }

        if (!found) {

            System.out.println("\n*** Node " + start + " IS THE NEW LEADER ***");

            for (int i = 1; i <= n; i++) {

                if (active[i] && i != start) {

                    System.out.println("Node " + start + " sends LEADER message to Node " + i);
                }
            }
        }
    }
}