package Queue;

import java.util.Stack;

class SortStack {

    static void sortedInsert(Stack<Integer> st, int value) {
        if (st.isEmpty() || st.peek() <= value) {
            st.push(value);
            return;
        }

        int temp = st.pop();

        sortedInsert(st, value);

        st.push(temp);
    }

    static void sort(Stack<Integer> st) {
        if (st.isEmpty()) {
            return;
        }

        int temp = st.pop();

        sort(st);

        sortedInsert(st, temp);
    }

    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();

        st.push(30);
        st.push(10);
        st.push(40);
        st.push(20);

        sort(st);

        System.out.println(st);
    }
}
