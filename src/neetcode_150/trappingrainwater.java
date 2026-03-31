package neetcode_150;

// Given n non-negative integers representing an elevation map where the width of each bar is 1, compute how much water it can trap after raining.
// Input: height = [0,1,0,2,1,0,1,3,2,1,2,1]
// Output: 6
// Explanation: The above elevation map (black section) is represented by array [0,1,0,2,1,0,1,3,2,1,2,1]. In this case, 6 units of rain water (blue section) are being trapped.

public class trappingrainwater {

    public static int trap(int[] height) {

        int totalWater = 0;
        int maxLeft = 0;
        int left = 0 ;
        int right = height.length -1;
        int maxRight = 0;
        while (left<right){
            if (height[left] < height[right]){
                if(height[left] >= maxLeft){
                    maxLeft = height[left];
                } else {
                    totalWater += maxLeft - height[left];
                }
                left ++;
            } else {
                if (height[right] >= maxRight) {
                maxRight = height[right];  
            } else {
                totalWater += maxRight - height[right];
            }
            right--;
            }

        }
        return totalWater;
    }

    public static void main(String[] args) {
       System.out.println(trap(new int[]{0,1,0,2,1,0,1,3,2,1,2,1}));
    }

}

//track what is max left and basically , if max is 0 we are not considering it
//loop over array, find current - maxleft if current is max, don't add anything to an array

