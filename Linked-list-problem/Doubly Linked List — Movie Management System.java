
public class Main {

    static class Movie {
        String title, director;
        int year;
        double rating;
        Movie prev, next;

        Movie(String t, String d, int y, double r) {
            title = t;
            director = d;
            year = y;
            rating = r;
        }
    }

    static Movie head, tail;

    static void addBeginning(String t, String d, int y, double r) {
        Movie m = new Movie(t, d, y, r);
        if (head == null) head = tail = m;
        else {
            m.next = head;
            head.prev = m;
            head = m;
        }
    }

    static void addEnd(String t, String d, int y, double r) {
        Movie m = new Movie(t, d, y, r);
        if (head == null) head = tail = m;
        else {
            tail.next = m;
            m.prev = tail;
            tail = m;
        }
    }

    static void addPosition(String t, String d, int y, double r, int pos) {
        if (pos <= 1) {
            addBeginning(t, d, y, r);
            return;
        }
        Movie temp = head;
        for (int i = 1; temp != null && i < pos - 1; i++)
            temp = temp.next;
        if (temp == null) return;
        if (temp == tail) {
            addEnd(t, d, y, r);
            return;
        }
        Movie m = new Movie(t, d, y, r);
        m.next = temp.next;
        m.prev = temp;
        temp.next.prev = m;
        temp.next = m;
    }

    static void remove(String title) {
        Movie temp = head;
        while (temp != null && !temp.title.equalsIgnoreCase(title))
            temp = temp.next;
        if (temp == null) return;

        if (temp.prev != null) temp.prev.next = temp.next;
        else head = temp.next;

        if (temp.next != null) temp.next.prev = temp.prev;
        else tail = temp.prev;
    }

    static void searchDirector(String director) {
        Movie temp = head;
        while (temp != null) {
            if (temp.director.equalsIgnoreCase(director))
                System.out.println(temp.title + " " + temp.rating);
            temp = temp.next;
        }
    }

    static void searchRating(double rating) {
        Movie temp = head;
        while (temp != null) {
            if (temp.rating == rating) System.out.println(temp.title);
            temp = temp.next;
        }
    }

    static void updateRating(String title, double rating) {
        Movie temp = head;
        while (temp != null) {
            if (temp.title.equalsIgnoreCase(title)) {
                temp.rating = rating;
                return;
            }
            temp = temp.next;
        }
    }

    static void forward() {
        Movie temp = head;
        while (temp != null) {
            System.out.println(temp.title + " " + temp.director +
                    " " + temp.year + " " + temp.rating);
            temp = temp.next;
        }
    }

    static void backward() {
        Movie temp = tail;
        while (temp != null) {
            System.out.println(temp.title);
            temp = temp.prev;
        }
    }

    public static void main(String[] args) {
        addEnd("Inception", "Nolan", 2010, 9.0);
        addEnd("Interstellar", "Nolan", 2014, 9.2);
        addBeginning("Avatar", "Cameron", 2009, 8.5);
        addPosition("Titanic", "Cameron", 1997, 8.8, 2);

        forward();
        backward();
        searchDirector("Nolan");
        searchRating(9.0);
        updateRating("Inception", 9.5);
        remove("Avatar");
    }
}
