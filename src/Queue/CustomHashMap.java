package Queue;

class CustomHashMap {

    class Node {
        int key;
        int value;
        Node next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    Node table[] = new Node[10];

    int hash(int key) {
        return Math.floorMod(key, table.length);
    }

    void put(int key, int value) {

        int index = hash(key);

        Node current = table[index];

        while (current != null) {
            if (current.key == key) {
                current.value = value;
                return;
            }

            current = current.next;
        }

        Node newNode = new Node(key, value);

        newNode.next = table[index];

        table[index] = newNode;
    }

    int get(int key) {

        int index = hash(key);

        Node current = table[index];

        while (current != null) {
            if (current.key == key) {
                return current.value;
            }

            current = current.next;
        }

        return -1;
    }

    void remove(int key) {

        int index = hash(key);

        Node current = table[index];
        Node previous = null;

        while (current != null) {

            if (current.key == key) {

                if (previous == null) {
                    table[index] = current.next;
                } else {
                    previous.next = current.next;
                }

                return;
            }

            previous = current;
            current = current.next;
        }
    }

    public static void main(String[] args) {

        CustomHashMap map = new CustomHashMap();

        map.put(1, 100);
        map.put(2, 200);

        System.out.println(map.get(1));

        map.remove(1);

        System.out.println(map.get(1));
    }
}
