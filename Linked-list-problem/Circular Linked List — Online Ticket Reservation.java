
public class Main {

    static class Ticket {
        int id, seat;
        String customer, movie, time;
        Ticket next;

        Ticket(int id, String customer, String movie,
               int seat, String time) {
            this.id = id;
            this.customer = customer;
            this.movie = movie;
            this.seat = seat;
            this.time = time;
        }
    }

    static Ticket head, tail;

    static void addTicket(int id, String customer, String movie,
                          int seat, String time) {
        Ticket t = new Ticket(id, customer, movie, seat, time);

        if (head == null) {
            head = tail = t;
            t.next = t;
        } else {
            tail.next = t;
            tail = t;
            tail.next = head;
        }
    }

    static void removeTicket(int id) {
        if (head == null) return;

        Ticket temp = head, prev = tail;

        do {
            if (temp.id == id) {
                if (head == tail) {
                    head = tail = null;
                } else {
                    prev.next = temp.next;
                    if (temp == head) head = temp.next;
                    if (temp == tail) tail = prev;
                    tail.next = head;
                }
                return;
            }
            prev = temp;
            temp = temp.next;
        } while (temp != head);
    }

    static void display() {
        if (head == null) {
            System.out.println("No bookings");
            return;
        }

        Ticket temp = head;

        do {
            System.out.println(temp.id + " " + temp.customer +
                    " " + temp.movie + " Seat: " + temp.seat +
                    " Time: " + temp.time);
            temp = temp.next;
        } while (temp != head);
    }

    static void searchCustomer(String name) {
        if (head == null) return;

        Ticket temp = head;
        do {
            if (temp.customer.equalsIgnoreCase(name))
                System.out.println(temp.id + " " + temp.movie);
            temp = temp.next;
        } while (temp != head);
    }

    static void searchMovie(String movie) {
        if (head == null) return;

        Ticket temp = head;
        do {
            if (temp.movie.equalsIgnoreCase(movie))
                System.out.println(temp.customer + " " + temp.seat);
            temp = temp.next;
        } while (temp != head);
    }

    static int countTickets() {
        if (head == null) return 0;

        int count = 0;
        Ticket temp = head;

        do {
            count++;
            temp = temp.next;
        } while (temp != head);

        return count;
    }

    public static void main(String[] args) {
        addTicket(101, "Aman", "Avatar", 10, "6 PM");
        addTicket(102, "Riya", "Titanic", 11, "7 PM");
        addTicket(103, "Rahul", "Avatar", 12, "8 PM");

        display();
        searchCustomer("Aman");
        searchMovie("Avatar");

        System.out.println("Total Tickets = " + countTickets());

        removeTicket(102);
        display();
    }
}
