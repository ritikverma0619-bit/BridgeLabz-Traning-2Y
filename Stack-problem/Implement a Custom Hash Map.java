
import java.util.*;

public class Main {
    static class MyHashMap {
        private LinkedList<int[]>[] buckets;
        private int size = 10;

        MyHashMap() {
            buckets = new LinkedList[size];

            for (int i = 0; i < size; i++)
                buckets[i] = new LinkedList<>();
        }

        int hash(int key) {
            return Math.floorMod(key, size);
        }

        void put(int key, int value) {
            int index = hash(key);

            for (int[] pair : buckets[index]) {
                if (pair[0] == key) {
                    pair[1] = value;
                    return;
                }
            }

            buckets[index].add(new int[]{key, value});
        }

        int get(int key) {
            int index = hash(key);

            for (int[] pair : buckets[index]) {
                if (pair[0] == key)
                    return pair[1];
            }

            return -1;
        }

        void remove(int key) {
            int index = hash(key);

            buckets[index].removeIf(pair -> pair[0] == key);
        }
    }

    public static void main(String[] args) {
        MyHashMap map = new MyHashMap();

        map.put(1, 100);
        map.put(2, 200);

        System.out.println(map.get(1));

        map.remove(1);

        System.out.println(map.get(1));
    }
}
