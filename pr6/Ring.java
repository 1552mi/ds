import java.util.Scanner;

public class Ring {

    static boolean active[];
    static int n;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter total number of nodes: ");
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

        System.out.println("\n--- Ring Election Started ---");

        int leader = start;
        int current = start;

        do {

            current = (current % n) + 1;

            if (active[current]) {

                System.out.println("Election message passed to Node " + current);

                if (current > leader) {
                    leader = current;
                }
            }

        } while (current != start);

        System.out.println("\n*** Node " + leader + " IS THE NEW LEADER ***");

        // Leader announcement
        current = leader;

        do {

            current = (current % n) + 1;

            if (active[current] && current != leader) {

                System.out.println("Leader message passed to Node " + current);
            }

        } while (current != leader);
    }
}