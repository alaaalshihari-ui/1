package Array;

import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        Arrayss arr = new Arrayss();

        int[] numbers = {1, 2, 3, 4, 5};

        arr.update(numbers, 1, 5);
       // arr.delete(numbers, 2);
        arr.shift_left_delete(numbers,2);
        arr.traverSal(numbers);

        // arr.LinearSearch(numbers, 5);
        // int result = arr.LinearSearch(numbers, 5);

       // int result = arr.LinearSearch(numbers, 33);
        arr.update(numbers, 1, 5);
        arr.delete(numbers, 2);
        arr.traverSal(numbers);

// arr.LinearSearch(numbers, 5);
// int result = arr.LinearSearch(numbers, 5);
// int result = arr.LinearSearch(numbers, 33);

        int result = arr.binarySearch(numbers, 74, 0, numbers.length - 1);

        if (result != -1)
            System.out.println("value found at index:" + result);
        else
            System.out.println("value not found");
    }
}