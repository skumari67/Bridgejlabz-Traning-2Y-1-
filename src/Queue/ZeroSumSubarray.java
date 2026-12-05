package Queue;

import java.util.HashMap;

class ZeroSumSubarray {

    static void findSubarrays(int arr[]) {

        HashMap<Integer, Integer> map = new HashMap<>();

        int sum = 0;

        map.put(0, 1);

        for (int i = 0; i < arr.length; i++) {

            sum = sum + arr[i];

            if (map.containsKey(sum)) {
                System.out.println("Zero sum subarray exists");
            }

            if (map.containsKey(sum)) {
                map.put(sum, map.get(sum) + 1);
            } else {
                map.put(sum, 1);
            }
        }
    }

    public static void main(String[] args) {
        int arr[] = {4, 2, -3, 1, 6};

        findSubarrays(arr);
    }
}
