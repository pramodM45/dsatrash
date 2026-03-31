package sorting;

import java.util.Arrays;


//this is stable version of counting sort
public class countingsort {
     public static void main(String[] args) {
        var arr = new int[]{8,3,1,1};
        var max = arr[0];
        for (int i = 0 ; i<arr.length;i++){
            if (arr[i]>max){
                max = arr[i];
            }
        }
        //make the buckets
        var count = new int[max+1];
        for (int i = 0 ; i<arr.length;i++) {
            count[arr[i]]++;
        }

        for (int i = 1 ; i<count.length;i++){
            count[i] = count[i-1] + count[i];
        }

        var result = new int[arr.length];
        for (int i = arr.length-1;i>=0;i--){
          var posToPush = count[arr[i]]-1;
          result[posToPush] = arr[i];
          count[arr[i]]--;
        }
        System.out.println(Arrays.toString(result));
    } 
}
