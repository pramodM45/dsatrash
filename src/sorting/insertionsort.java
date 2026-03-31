package sorting;

import java.util.Arrays;

public class insertionsort {
    public static void main(String[] args) {
        var arr = new int[]{8,3,1};
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i]; // The "number" we are currently placing
            int j = i - 1;

            // Shift elements of arr[0..i-1] that are greater than the key
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j]; // Shifting: moving the larger number to the right
                j--;
            }
            
            // Drop the key into its final "hole"
            arr[j + 1] = key;
        }
        System.out.println(Arrays.toString(arr));
    }
}

//best analogy is like taking cards and sorting, 
// like let's say take 8 in to your hand, you have nothing to sort
// now take 3 to your hand, compare it with 8, it is greater, so shift 8 to right, to free up one space for 3, insert 3 there
// now take 1 to your hand, compare it with 8, compare it with 3, and then shift both to right, now your inner pointer is at 0 ideally,
// as you have done j--, now just insert it at a[j+1] the opened up space

