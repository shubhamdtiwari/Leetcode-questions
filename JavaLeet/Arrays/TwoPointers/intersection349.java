package JavaLeet.Arrays.TwoPointers;

import java.util.Arrays;

public class intersection349 {
    public static void main(String[] args) {
        int[] nums1 = {1,2,3,4,2};
        int[] nums2 = {1,2,4,5,2};

       int[] ans = (intersection(nums1, nums2));

       for(int e : ans){
        System.out.print(e);
       }
        
    }

    static int[] intersection(int[] nums1, int[] nums2){
        int[] result = new int[Math.min(nums1.length,nums2.length)];
        int count = 0;

        for(int i = 0; i < nums1.length; i++){
            for(int j = 0; j < nums2.length; j++){
               

                if(nums1[i] == nums2[j]){
                    boolean alreadyExit = false;

                    for(int k = 0; k < count; k++){
                        if(result[k] == nums1[i]){
                            alreadyExit = true;
                            break;
                        }
                    }

                    if(!alreadyExit){
                        result[count] = nums1[i];
                        count++;
                    }
                    break;
                }

            }
        }
        return Arrays.copyOf(result, count);
    }
}
