// Online Java Compiler (Editor)
// Write and run Java online using this editor.

public class MergeSortedArray {

    public static int[] returnMergeSortedArray(int[]a, int[]b){


        int l1 = a.length;
        int l2 = b.length;

        int[] ans = new int[l1+l2];

        int i=0; int j=0;

        int temp = 0;
        


         while(i < a.length && j < b.length){
           if(a[i] <= b[j]){
              ans[temp] = a[i];
              temp++;
               i++;
           }else{
              ans[temp] = b[j];
              j++;
               temp++;
               
           }
         }
 
         while(i < a.length){
            ans[temp] = a[i];
            i++;
             temp++;
         }

         while(j < b.length){
            ans[temp] = b[j];
            temp++;
             j++;
         }

         return ans;
  
    }

    public static void main(String[] args) {
        
        int[] inp1 = {1, 2, 4, 7};

        int[] inp2 = {0, 5, 6, 8};

        int [] ans = returnMergeSortedArray(inp1, inp2);

        for(int i=0; i < ans.length; i++){
            System.out.print(ans[i] + " ");
        }
        
    }
    
}
