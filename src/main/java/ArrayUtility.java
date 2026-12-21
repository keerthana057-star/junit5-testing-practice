class ArrayUtility {

    int findMax(int[] arr) {

        int max = arr[0];

        for (int num : arr) {
            if (num > max) {
                max = num;
            }
        }

        return max;
    }

    int sum(int[] arr) {

        int total = 0;

        for (int num : arr) {
            total += num;
        }

        return total;
    }
}
