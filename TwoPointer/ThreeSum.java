import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ThreeSum {


    public static List<List<Integer>> returnThreeSumZero(int[] inp){


        Arrays.sort(inp);

        List<List<Integer>> list = new ArrayList<>();
        int n = inp.length;

        // inp[left] + inp[right] + inp[i] = 0;
        // -inp[i] = inp[left] + inp[right];
        
        for(int i=0; i < n-2; i++){


            if(i > 0 && inp[i] == inp[i-1]){
                continue;
            }

            int target = -inp[i];

            int left = i+1;
            int right = n-1;


            while(left < right){
                int sum = inp[left] + inp[right];

                if(sum == target){
                  list.add(Arrays.asList(inp[left], inp[right], inp[i]));

                  while(left < right && inp[left] == inp[left+1]){
                    left++;
                  }

                   while(left < right && inp[right] == inp[right-1]){
                     right--;
                  }
                  
                  left++;
                  right--;
                }else if(sum < target){
                    left++;
                }else{
                    right--;
                }

            }

        }

        return list;
        
    }

   
     public static int returnThreeSumTarget(int[] inp, int target){


        Arrays.sort(inp);

       
        int n = inp.length;

        int closest = inp[0]+inp[1]+inp[2];

        // inp[left] + inp[right] + inp[i] = 0;
        // -inp[i] = inp[left] + inp[right];
        
        for(int i=0; i < n-2; i++){


            int left = i+1;
            int right = n-1;


            while(left < right){
                int sum = inp[i] + inp[left] + inp[right];

                if(Math.abs(sum-target) < Math.abs(closest-target)){
                    closest = sum;
                }

                if(sum == target){
                    return sum;
                }else if(sum < target){
                    left++;
                }else{
                    right--;
                }

            }

        }

        return closest;
        
    }



    public static void main(String[] args) {

        int[] nums = {0,0,0};
        int target = 3;
        List<List<Integer>> ans = returnThreeSumZero(nums);

        int ans2 = returnThreeSumTarget(nums, target);

       System.out.println("The Sum closest to target : "+ ans2);

        System.out.println("Three sum whose sum is zero is : "+ ans);
        
    }
    
}
