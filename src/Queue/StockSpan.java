package Queue;

import java.util.Stack;

class StockSpan {

    static void calculateSpan(int price[]) {
        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < price.length; i++) {

            while (!st.isEmpty() &&
                    price[st.peek()] <= price[i]) {
                st.pop();
            }

            if (st.isEmpty()) {
                System.out.print((i + 1) + " ");
            } else {
                System.out.print((i - st.peek()) + " ");
            }

            st.push(i);
        }
    }

    public static void main(String[] args) {
        int price[] = {100, 80, 60, 70, 60, 75, 85};

        calculateSpan(price);
    }
}
