import java.util.*;

public class SmartDineSystem {

    static class MenuItem {
        int id;
        String name;
        double price;

        MenuItem(int id, String name, double price) {
            this.id = id;
            this.name = name;
            this.price = price;
        }

        @Override
        public String toString() {
            return id + " | " + name + " | Rs." + price;
        }
    }
    static class Order {
        int orderId;
        String customerName;
        String foodName;
        double bill;
        int priority;

        Order(int orderId, String customerName, String foodName, double bill, int priority) {
            this.orderId = orderId;
            this.customerName = customerName;
            this.foodName = foodName;
            this.bill = bill;
            this.priority = priority;
        }

        @Override
        public String toString() {
            return "Order #" + orderId + " | " + customerName + " | " + foodName + " | Rs." + bill;
        }
    }

    static class Reservation {
        int tableNo;
        String customerName;

        Reservation(int tableNo, String customerName) {
            this.tableNo = tableNo;
            this.customerName = customerName;
        }

        @Override
        public String toString() {
            return "Table " + tableNo + " -> " + customerName;
        }
    }

    static class Node {
        MenuItem item;
        Node left, right;

        Node(MenuItem item) {
            this.item = item;
        }
    }

    static class BST {
        Node root;

        void insert(MenuItem item) {
            root = insertRec(root, item);
        }

        Node insertRec(Node root, MenuItem item) {
            if (root == null) return new Node(item);

            if (item.id < root.item.id)
                root.left = insertRec(root.left, item);
            else if (item.id > root.item.id)
                root.right = insertRec(root.right, item);

            return root;
        }

        MenuItem search(Node root, int id) {
            if (root == null) return null;

            if (root.item.id == id)
                return root.item;

            if (id < root.item.id)
                return search(root.left, id);
            else
                return search(root.right, id);
        }
    }

    static ArrayList<MenuItem> menu = new ArrayList<>();
    static Queue<Order> normalOrders = new LinkedList<>();
    static PriorityQueue<Order> vipOrders = new PriorityQueue<>((a, b) -> b.priority - a.priority);
    static HashMap<Integer, Reservation> reservations = new HashMap<>();
    static Stack<Order> history = new Stack<>();
    static BST bst = new BST();

    static void addMenu(Scanner sc) {
        System.out.println("\n--- Add Menu Item ---");
        System.out.print("ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Price: ");
        double price = sc.nextDouble();
        sc.nextLine();

        MenuItem item = new MenuItem(id, name, price);
        menu.add(item);
        bst.insert(item);

        System.out.println(">> Menu Item Added Successfully!");
    }

    static void showMenu() {
        System.out.println("\n--- Current Menu ---");
        if (menu.isEmpty()) {
            System.out.println("(The menu is currently empty)");
            return;
        }
        for (MenuItem m : menu) {
            System.out.println(m);
        }
    }

    static void sortMenu() {
        if (menu.isEmpty()) {
            System.out.println("\n>> Nothing to sort. Menu is empty!");
            return;
        }
        menu.sort(Comparator.comparingDouble(m -> m.price));
        System.out.println("\n>> Menu sorted by price successfully!");
    }

    static MenuItem binarySearch(int id) {
        int l = 0, r = menu.size() - 1;

        while (l <= r) {
            int mid = (l + r) / 2;

            if (menu.get(mid).id == id)
                return menu.get(mid);
            else if (menu.get(mid).id < id)
                l = mid + 1;
            else
                r = mid - 1;
        }
        return null;
    }

    static void addNormalOrder(Scanner sc) {
        System.out.println("\n--- Add Normal Order ---");
        System.out.print("Order ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Customer Name: ");
        String c = sc.nextLine();

        System.out.print("Food Item: ");
        String f = sc.nextLine();

        System.out.print("Bill Amount: ");
        double b = sc.nextDouble();
        sc.nextLine();

        normalOrders.add(new Order(id, c, f, b, 0));
        System.out.println(">> Normal Order Added to Queue.");
    }

    static void addVIPOrder(Scanner sc) {
        System.out.println("\n--- Add VIP Order ---");
        System.out.print("Order ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Customer Name: ");
        String c = sc.nextLine();

        System.out.print("Food Item: ");
        String f = sc.nextLine();

        System.out.print("Bill Amount: ");
        double b = sc.nextDouble();
        sc.nextLine();

        System.out.print("Priority (1-10, higher is faster): ");
        int p = sc.nextInt();
        sc.nextLine();

        vipOrders.add(new Order(id, c, f, b, p));
        System.out.println(">> VIP Order Added to Priority Queue.");
    }

    static void processOrder() {
        Order o;

        if (!vipOrders.isEmpty()) {
            o = vipOrders.poll();
        } else if (!normalOrders.isEmpty()) {
            o = normalOrders.poll();
        } else {
            System.out.println("\n>> Active Queue Status: No pending orders to process.");
            return;
        }

        System.out.println("\n>> Processing Order: " + o);
        history.push(o);
        System.out.println(">> Order has been completed and sent to history.");
    }

    static void reserve(Scanner sc) {
        System.out.println("\n--- Make Reservation ---");
        System.out.print("Table No: ");
        int t = sc.nextInt();
        sc.nextLine();

        System.out.print("Customer Name: ");
        String c = sc.nextLine();

        reservations.put(t, new Reservation(t, c));
        System.out.println(">> Table Reserved!");
    }

    static void showReservations() {
        System.out.println("\n--- Current Table Reservations ---");
        if (reservations.isEmpty()) {
            System.out.println("(No active table reservations)");
            return;
        }
        for (Reservation r : reservations.values()) {
            System.out.println(r);
        }
    }

    static void showHistory() {
        System.out.println("\n--- Processed Order History ---");
        if (history.isEmpty()) {
            System.out.println("(Order history is empty. Try processing an order first!)");
            return;
        }

        for (int i = history.size() - 1; i >= 0; i--) {
            System.out.println(history.get(i));
        }
    }

    static void billing() {
        System.out.println("\n--- Billing Statements ---");
        double total = 0;

        for (Order o : history) {
            total += o.bill;
        }

        System.out.println("Total Bill: Rs." + total);
    }

    static void searchBST(Scanner sc) {
        System.out.println("\n--- BST Menu Search ---");
        System.out.print("Enter Menu Item ID to find: ");
        int id = sc.nextInt();
        sc.nextLine();

        MenuItem m = bst.search(bst.root, id);

        if (m != null)
            System.out.println("Found in BST -> " + m);
        else
            System.out.println(">> Item ID " + id + " not found in the Binary Search Tree.");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== SMART DINE SYSTEM =====");
            System.out.println("1. Add Menu");
            System.out.println("2. Show Menu");
            System.out.println("3. Sort Menu");
            System.out.println("4. Binary Search Menu");
            System.out.println("5. Add Normal Order");
            System.out.println("6. Add VIP Order");
            System.out.println("7. Process Order");
            System.out.println("8. Reserve Table");
            System.out.println("9. Show Reservations");
            System.out.println("10. Show Order History");
            System.out.println("11. Billing");
            System.out.println("12. BST Search");
            System.out.println("13. Exit");
            System.out.print("Choose: ");

            if (!sc.hasNextInt()) {
                System.out.println(">> Error: Please input an actual number choice!");
                sc.nextLine();
                continue;
            }

            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1:  addMenu(sc); break;
                case 2:  showMenu(); break;
                case 3:  sortMenu(); break;
                case 4:
                    System.out.println("\n--- Sorted Binary Search ---");
                    System.out.print("Enter Menu ID to Search: ");
                    int id1 = sc.nextInt();
                    sc.nextLine();
                    MenuItem res = binarySearch(id1);
                    System.out.println(res != null ? "Found: " + res : ">> Not Found in menu list.");
                    break;
                case 5:  addNormalOrder(sc); break;
                case 6:  addVIPOrder(sc); break;
                case 7:  processOrder(); break;
                case 8:  reserve(sc); break;
                case 9:  showReservations(); break;
                case 10: showHistory(); break;
                case 11: billing(); break;
                case 12: searchBST(sc); break;
                case 13:
                    System.out.println("\nThank You for using Smart Dine System!");
                    sc.close();
                    System.exit(0);
                default:
                    System.out.println(">> Invalid Selection! Please input a value between 1 and 13.");
            }
        }
    }
}