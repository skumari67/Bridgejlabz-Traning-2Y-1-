package Queue;

import java.util.HashMap;

class PairSum {

    static void findPair(int arr[], int target) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {

            int required = target - arr[i];

            if (map.containsKey(required)) {
                System.out.println(required + " + " + arr[i]);
                return;
            }

            map.put(arr[i], i);
        }

        System.out.println("Pair not found");
    }

    public static void main(String[] args) {

        int arr[] = {2, 7, 11, 15};

        findPair(arr, 9);
    }
}
