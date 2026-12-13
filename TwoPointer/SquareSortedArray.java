public class SquareSortedArray {

    public static int[] squareSortedArray(int[]inp){

        // Create Two array 1. In one store squares of negative element
                            // 2. In another one store the squares of positive element of the array
                            // 3. Check if size of the positive array is zero that means, 
                            // array is already sorted and it doesn't contains any negative element and return.
                            // 4. If size of negative array contains element, reverse the array(because -ve array, once sqaured truns descending order) 
                            // 5. If array contains both negative and positive then merge them and return the array.



        // Store the largest element at the end of the array using the k pointer
        int[] ans = new int[inp.length];

        int i=0;
        int j = inp.length-1;

        int k = inp.length-1;

        while(i <= j){
           int first = inp[i] * inp[i];
           int last = inp[j] * inp[j];

           if(first > last){
              ans[k--] = first;
              i++;
           }else{
              ans[k--] = last;
              j--;
           }
        }
        return ans;
    }

    public static void main(String[] args) {

        int[] inp = {-4, -1, 0, 3, 10};

        int[] output = squareSortedArray(inp);

        for(int a: output){
            System.out.print(a+" ");
        }
        
    }
    
}
