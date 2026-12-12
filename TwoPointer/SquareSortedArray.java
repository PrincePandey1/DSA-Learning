public class SquareSortedArray {

    public static int[] squareSortedArray(int[]inp){

        int[] ans = new int[inp.length];

        int i=0;
        int j=inp.length-1;

        int k = 0;

        while(i <= j){
           int first = inp[i] * inp[i];
           int last = inp[j] * inp[j];

           if(first < last){
              ans[k] = first;
              k++;
              i++;
           }else{
              ans[k] = last;
              k++;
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
