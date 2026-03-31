package sorting;

import java.util.Arrays;

public class bubblesort {
   
    public static void main(String[] args) {
        var arr = new int[]{8,3,1};
        for (int i = arr.length-1; i >0; i--) {
            for (int j = 0 ; j<i ; j++){
                if (arr[j]>arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        System.out.println(Arrays.toString(arr));
    } 
}

//this is bullshit, take a pair of numbers, swap them if the first one is greater than second one
//by the end of it you will have the big one at last

//for early exit, if it doesn't swap anything in one pass, you can exit