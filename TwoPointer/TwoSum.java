import java.util.ArrayList;
import java.util.HashMap;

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
    public static ArrayList findTwoSumUsingHashMap(int[]numbers, int target){

        HashMap<Integer, Integer> map = new HashMap<>();
        ArrayList<Integer> list = new ArrayList<>();

        // a+b = c ---> b = c-a;

        for(int a: numbers){
            
             int temp = target - int[a];

           map.put(temp, map.getOrDefault(temp)+1, 0);
        }


        int count = 0;

        for(int i=0; i < numbers.length; i++){

            int key = target - numbers[i]

            if(map.containsKey(key) && count <= 2){
                list.add(i);
                count++;
            }
        }

         return list;

    }


    public static void main(String[] args) {

        int[] inp = {2,3,5,7};
        int target = 8;

      ArrayList<Integer> l = findTwoSum(inp, target);

   //   ArrayList<Integer> l = findTwoSumUsingHashMap(inp, target);

        System.out.println("Two sum number is : " + l);
 
    }
}