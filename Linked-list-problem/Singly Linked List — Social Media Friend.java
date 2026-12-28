
import java.util.*;

public class Main {

    static class User {
        int id, age;
        String name;
        ArrayList<Integer> friends = new ArrayList<>();
        User next;

        User(int id, String name, int age) {
            this.id = id;
            this.name = name;
            this.age = age;
        }
    }

    static User head;

    static void addUser(int id, String name, int age) {
        User u = new User(id, name, age);
        u.next = head;
        head = u;
    }

    static User findUser(int id) {
        User temp = head;
        while (temp != null) {
            if (temp.id == id) return temp;
            temp = temp.next;
        }
        return null;
    }

    static void addFriend(int id1, int id2) {
        User u1 = findUser(id1);
        User u2 = findUser(id2);

        if (u1 != null && u2 != null && id1 != id2) {
            if (!u1.friends.contains(id2)) u1.friends.add(id2);
            if (!u2.friends.contains(id1)) u2.friends.add(id1);
        }
    }

    static void removeFriend(int id1, int id2) {
        User u1 = findUser(id1);
        User u2 = findUser(id2);

        if (u1 != null) u1.friends.remove(Integer.valueOf(id2));
        if (u2 != null) u2.friends.remove(Integer.valueOf(id1));
    }

    static void mutualFriends(int id1, int id2) {
        User u1 = findUser(id1);
        User u2 = findUser(id2);

        if (u1 == null || u2 == null) return;

        for (int id : u1.friends) {
            if (u2.friends.contains(id)) System.out.println(id);
        }
    }

    static void displayFriends(int id) {
        User u = findUser(id);
        if (u != null) System.out.println(u.friends);
    }

    static void searchName(String name) {
        User temp = head;
        while (temp != null) {
            if (temp.name.equalsIgnoreCase(name))
                System.out.println(temp.id + " " + temp.name);
            temp = temp.next;
        }
    }

    static void countFriends() {
        User temp = head;
        while (temp != null) {
            System.out.println(temp.name + ": " + temp.friends.size());
            temp = temp.next;
        }
    }

    public static void main(String[] args) {
        addUser(1, "Aman", 20);
        addUser(2, "Riya", 21);
        addUser(3, "Rahul", 22);
        addUser(4, "Neha", 20);

        addFriend(1, 2);
        addFriend(1, 3);
        addFriend(2, 3);
        addFriend(2, 4);

        displayFriends(1);
        mutualFriends(1, 2);
        searchName("Riya");
        countFriends();

        removeFriend(1, 2);
    }
}
