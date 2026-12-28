
public class Main {

    static class Task {
        int id, priority;
        String name, dueDate;
        Task next;

        Task(int id, String name, int priority, String dueDate) {
            this.id = id;
            this.name = name;
            this.priority = priority;
            this.dueDate = dueDate;
        }
    }

    static Task head, tail, current;

    static void addBeginning(int id, String name, int p, String date) {
        Task t = new Task(id, name, p, date);
        if (head == null) {
            head = tail = t;
            t.next = t;
        } else {
            t.next = head;
            head = t;
            tail.next = head;
        }
        if (current == null) current = head;
    }

    static void addEnd(int id, String name, int p, String date) {
        Task t = new Task(id, name, p, date);
        if (head == null) {
            head = tail = t;
            t.next = t;
        } else {
            tail.next = t;
            tail = t;
            tail.next = head;
        }
        if (current == null) current = head;
    }

    static void addPosition(int id, String name, int p, String date, int pos) {
        if (pos <= 1 || head == null) {
            addBeginning(id, name, p, date);
            return;
        }
        Task temp = head;
        int i = 1;
        while (i < pos - 1 && temp != tail) {
            temp = temp.next;
            i++;
        }
        if (temp == tail) {
            addEnd(id, name, p, date);
            return;
        }
        Task t = new Task(id, name, p, date);
        t.next = temp.next;
        temp.next = t;
    }

    static void remove(int id) {
        if (head == null) return;

        Task temp = head, prev = tail;

        do {
            if (temp.id == id) {
                if (temp == head && temp == tail) {
                    head = tail = current = null;
                } else {
                    prev.next = temp.next;
                    if (temp == head) head = temp.next;
                    if (temp == tail) tail = prev;
                    if (temp == current) current = temp.next;
                    tail.next = head;
                }
                return;
            }
            prev = temp;
            temp = temp.next;
        } while (temp != head);
    }

    static void viewCurrent() {
        if (current == null) System.out.println("No tasks");
        else System.out.println(current.id + " " + current.name);
    }

    static void nextTask() {
        if (current != null) {
            current = current.next;
            viewCurrent();
        }
    }

    static void searchPriority(int p) {
        if (head == null) return;
        Task temp = head;
        do {
            if (temp.priority == p) System.out.println(temp.name);
            temp = temp.next;
        } while (temp != head);
    }

    static void display() {
        if (head == null) return;
        Task temp = head;
        do {
            System.out.println(temp.id + " " + temp.name + " " +
                    temp.priority + " " + temp.dueDate);
            temp = temp.next;
        } while (temp != head);
    }

    public static void main(String[] args) {
        addEnd(1, "Study", 1, "28-12-2026");
        addEnd(2, "Assignment", 2, "29-12-2026");
        addBeginning(3, "Revision", 1, "30-12-2026");
        addPosition(4, "Practice", 3, "31-12-2026", 2);

        display();
        viewCurrent();
        nextTask();
        searchPriority(1);
        remove(2);
        display();
    }
}
