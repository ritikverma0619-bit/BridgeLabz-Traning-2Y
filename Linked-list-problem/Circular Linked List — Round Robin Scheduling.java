
import java.util.*;

public class Main {

    static class Process {
        int id, burst, priority, remaining;
        Process next;

        Process(int id, int burst, int priority) {
            this.id = id;
            this.burst = burst;
            this.priority = priority;
            this.remaining = burst;
        }
    }

    static Process head, tail;

    static void addProcess(int id, int burst, int priority) {
        Process p = new Process(id, burst, priority);
        if (head == null) {
            head = tail = p;
            p.next = p;
        } else {
            tail.next = p;
            tail = p;
            tail.next = head;
        }
    }

    static void display() {
        if (head == null) {
            System.out.println("No processes");
            return;
        }
        Process temp = head;
        do {
            System.out.print("P" + temp.id + "(" + temp.remaining + ") ");
            temp = temp.next;
        } while (temp != head);
        System.out.println();
    }

    static void removeProcess(int id) {
        if (head == null) return;

        Process temp = head, prev = tail;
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

    static void schedule(int quantum) {
        int total = 0;
        int waitingSum = 0;
        int turnaroundSum = 0;

        if (head == null) return;

        int count = 0;
        Process temp = head;
        do {
            count++;
            total += temp.burst;
            temp = temp.next;
        } while (temp != head);

        int[] completion = new int[1000];
        int[] ids = new int[1000];
        int[] bursts = new int[1000];

        int index = 0;
        temp = head;
        do {
            ids[index] = temp.id;
            bursts[index] = temp.burst;
            index++;
            temp = temp.next;
        } while (temp != head);

        int time = 0;
        boolean active = true;

        while (active) {
            active = false;
            temp = head;

            if (temp == null) break;

            do {
                if (temp.remaining > 0) {
                    active = true;
                    int execute = Math.min(quantum, temp.remaining);
                    temp.remaining -= execute;
                    time += execute;

                    if (temp.remaining == 0) {
                        for (int x = 0; x < count; x++) {
                            if (ids[x] == temp.id) {
                                completion[x] = time;
                                break;
                            }
                        }
                    }
                }
                temp = temp.next;
            } while (temp != head);

            display();
        }

        for (int x = 0; x < count; x++) {
            int turnaround = completion[x];
            int waiting = turnaround - bursts[x];
            turnaroundSum += turnaround;
            waitingSum += waiting;
        }

        System.out.println("Average Waiting Time = " +
                (double) waitingSum / count);
        System.out.println("Average Turnaround Time = " +
                (double) turnaroundSum / count);
    }

    public static void main(String[] args) {
        addProcess(1, 5, 1);
        addProcess(2, 3, 2);
        addProcess(3, 8, 1);

        schedule(2);
    }
}
