
public class Main {

    static class Item {
        int id, quantity;
        String name;
        double price;
        Item next;

        Item(int id, String name, int quantity, double price) {
            this.id = id;
            this.name = name;
            this.quantity = quantity;
            this.price = price;
        }
    }

    static Item head;

    static void addBeginning(int id, String name, int q, double p) {
        Item item = new Item(id, name, q, p);
        item.next = head;
        head = item;
    }

    static void addEnd(int id, String name, int q, double p) {
        Item item = new Item(id, name, q, p);
        if (head == null) {
            head = item;
            return;
        }
        Item temp = head;
        while (temp.next != null) temp = temp.next;
        temp.next = item;
    }

    static void addPosition(int id, String name, int q, double p, int pos) {
        if (pos <= 1) {
            addBeginning(id, name, q, p);
            return;
        }
        Item temp = head;
        for (int i = 1; temp != null && i < pos - 1; i++)
            temp = temp.next;
        if (temp == null) return;
        Item item = new Item(id, name, q, p);
        item.next = temp.next;
        temp.next = item;
    }

    static void remove(int id) {
        if (head == null) return;
        if (head.id == id) {
            head = head.next;
            return;
        }
        Item temp = head;
        while (temp.next != null && temp.next.id != id)
            temp = temp.next;
        if (temp.next != null) temp.next = temp.next.next;
    }

    static void updateQuantity(int id, int quantity) {
        Item temp = head;
        while (temp != null) {
            if (temp.id == id) {
                temp.quantity = quantity;
                return;
            }
            temp = temp.next;
        }
    }

    static void searchId(int id) {
        Item temp = head;
        while (temp != null) {
            if (temp.id == id) {
                System.out.println(temp.name + " " + temp.quantity);
                return;
            }
            temp = temp.next;
        }
        System.out.println("Item not found");
    }

    static void searchName(String name) {
        Item temp = head;
        while (temp != null) {
            if (temp.name.equalsIgnoreCase(name))
                System.out.println(temp.id + " " + temp.name);
            temp = temp.next;
        }
    }

    static void totalValue() {
        double total = 0;
        Item temp = head;
        while (temp != null) {
            total += temp.price * temp.quantity;
            temp = temp.next;
        }
        System.out.println("Total Value = " + total);
    }

    static void sortByPrice(boolean ascending) {
        for (Item i = head; i != null; i = i.next) {
            for (Item j = i.next; j != null; j = j.next) {
                if ((ascending && i.price > j.price) ||
                    (!ascending && i.price < j.price)) {
                    double p = i.price;
                    i.price = j.price;
                    j.price = p;

                    int q = i.quantity;
                    i.quantity = j.quantity;
                    j.quantity = q;

                    int id = i.id;
                    i.id = j.id;
                    j.id = id;

                    String name = i.name;
                    i.name = j.name;
                    j.name = name;
                }
            }
        }
    }

    static void sortByName(boolean ascending) {
        for (Item i = head; i != null; i = i.next) {
            for (Item j = i.next; j != null; j = j.next) {
                int cmp = i.name.compareToIgnoreCase(j.name);
                if ((ascending && cmp > 0) || (!ascending && cmp < 0)) {
                    int id = i.id;
                    i.id = j.id;
                    j.id = id;

                    String name = i.name;
                    i.name = j.name;
                    j.name = name;

                    int q = i.quantity;
                    i.quantity = j.quantity;
                    j.quantity = q;

                    double p = i.price;
                    i.price = j.price;
                    j.price = p;
                }
            }
        }
    }

    static void display() {
        Item temp = head;
        while (temp != null) {
            System.out.println(temp.id + " " + temp.name +
                    " " + temp.quantity + " " + temp.price);
            temp = temp.next;
        }
    }

    public static void main(String[] args) {
        addEnd(101, "Laptop", 5, 50000);
        addEnd(102, "Mouse", 10, 500);
        addBeginning(100, "Keyboard", 8, 1000);
        addPosition(103, "Monitor", 4, 8000, 2);

        display();
        updateQuantity(101, 7);
        searchId(101);
        searchName("Mouse");
        totalValue();

        sortByPrice(true);
        display();

        sortByName(true);
        display();

        remove(102);
    }
}
