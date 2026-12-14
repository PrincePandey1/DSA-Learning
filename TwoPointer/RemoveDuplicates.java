public class RemoveDuplicates {

    public static int returnRemoveDuplicates(int[] inp){
   
        //Approach-1 
        //We can use TressSet(Store unique value and maintains the order) to store the unique elements then return the size of the array


          int i=0;

          for(int j=1; j<inp.length; j++){
               if(inp[i] != inp[j]){
                  i++;
                  inp[i] = inp[j];
               }
          }
          return i+1;
    }
    
    public static void main(String[] args) {

        int [] inp = {0, 1, 1, 2, 4, 9, 9};
        System.out.println(returnRemoveDuplicates(inp));
        
    }
}
