
public class Main {

    static class Book {
        String title, author, genre;
        int id;
        boolean available;
        Book prev, next;

        Book(String t, String a, String g, int id, boolean av) {
            title = t;
            author = a;
            genre = g;
            this.id = id;
            available = av;
        }
    }

    static Book head, tail;

    static void addBeginning(String t, String a, String g, int id, boolean av) {
        Book b = new Book(t, a, g, id, av);
        if (head == null) head = tail = b;
        else {
            b.next = head;
            head.prev = b;
            head = b;
        }
    }

    static void addEnd(String t, String a, String g, int id, boolean av) {
        Book b = new Book(t, a, g, id, av);
        if (head == null) head = tail = b;
        else {
            tail.next = b;
            b.prev = tail;
            tail = b;
        }
    }

    static void addPosition(String t, String a, String g, int id,
                            boolean av, int pos) {
        if (pos <= 1) {
            addBeginning(t, a, g, id, av);
            return;
        }
        Book temp = head;
        for (int i = 1; temp != null && i < pos - 1; i++)
            temp = temp.next;
        if (temp == null) return;
        if (temp == tail) {
            addEnd(t, a, g, id, av);
            return;
        }
        Book b = new Book(t, a, g, id, av);
        b.next = temp.next;
        b.prev = temp;
        temp.next.prev = b;
        temp.next = b;
    }

    static void remove(int id) {
        Book temp = head;
        while (temp != null && temp.id != id) temp = temp.next;
        if (temp == null) return;

        if (temp.prev != null) temp.prev.next = temp.next;
        else head = temp.next;

        if (temp.next != null) temp.next.prev = temp.prev;
        else tail = temp.prev;
    }

    static void searchTitle(String title) {
        Book temp = head;
        while (temp != null) {
            if (temp.title.equalsIgnoreCase(title))
                System.out.println(temp.title + " " + temp.author);
            temp = temp.next;
        }
    }

    static void searchAuthor(String author) {
        Book temp = head;
        while (temp != null) {
            if (temp.author.equalsIgnoreCase(author))
                System.out.println(temp.title);
            temp = temp.next;
        }
    }

    static void updateAvailability(int id, boolean status) {
        Book temp = head;
        while (temp != null) {
            if (temp.id == id) {
                temp.available = status;
                return;
            }
            temp = temp.next;
        }
    }

    static void forward() {
        Book temp = head;
        while (temp != null) {
            System.out.println(temp.id + " " + temp.title + " " +
                    temp.author + " " + temp.genre + " " + temp.available);
            temp = temp.next;
        }
    }

    static void backward() {
        Book temp = tail;
        while (temp != null) {
            System.out.println(temp.id + " " + temp.title);
            temp = temp.prev;
        }
    }

    static int countBooks() {
        int count = 0;
        Book temp = head;
        while (temp != null) {
            count++;
            temp = temp.next;
        }
        return count;
    }

    public static void main(String[] args) {
        addEnd("Java", "James Gosling", "Programming", 101, true);
        addEnd("DSA", "Mark Allen", "Education", 102, false);
        addBeginning("Python", "Guido", "Programming", 100, true);
        addPosition("C++", "Bjarne", "Programming", 103, true, 2);

        forward();
        backward();
        searchTitle("Java");
        searchAuthor("Guido");
        updateAvailability(102, true);
        remove(100);

        System.out.println("Total Books = " + countBooks());
    }
}
