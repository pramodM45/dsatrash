package sorting;

import java.util.Arrays;

public class selectionsort {
     public static void main(String[] args) {
        var arr = new int[]{8,3,1};
        for (int i = 0 ; i<arr.length-1;i++){
            var minIndex = i;
            for (int j = i; j <arr.length ; j++) {
                if (arr[j]<arr[minIndex]){
                    minIndex = j;
                }
            }
           var temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
        }
        System.out.println(Arrays.toString(arr));
    } 
}
