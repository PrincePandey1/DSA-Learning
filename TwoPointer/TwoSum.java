import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TwoSum{

    public static ArrayList findTwoSum(int[]numbers, int target){

        ArrayList<Integer> list = new ArrayList<>();
      
         int first = 0;
         int last = numbers.length-1;


         while(first < last){

             int sum = numbers[first]+numbers[last];

             if(sum == target){
                list.add(numbers[first]);
                list.add(numbers[last]);

                 break;
             }else if(sum < target){
                first++;
             }else{
                last--;
             }
         }

         return list;

    }

// Using Hashmap
    public static List<Integer> findTwoSumUsingHashMap(int[]numbers, int target){

        Map<Integer, Integer> map = new HashMap<>();
        

        // a+b = c ---> b = c-a;

        for(int i=0; i < numbers.length; i++){
            
             int temp = target - numbers[i];
             
             if(map.containsKey(temp)){
            return  Arrays.asList(map.get(temp), i);
             
        }

         map.put(numbers[i], i);
       
        }

         return new ArrayList<>();
    }


    public static void main(String[] args) {

        int[] inp = {2,7, 11, 15};
        int target = 18;

     // ArrayList<Integer> l = findTwoSum(inp, target);

      List<Integer> l = findTwoSumUsingHashMap(inp, target);

        System.out.println("Two sum number is : " + l);
 
    }
}