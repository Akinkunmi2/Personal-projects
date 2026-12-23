import java.util.Arrays;
public class LargestElementsInArray{
  public static void main(String[] args){ 
    int[] elements = {89,2,48,20,33,15,88};
     int largestElementsInArray = elements[0];
    for(int counter = 0; counter < elements.length; counter++){
      if(elements[counter] > largestElementsInArray  ){
        largestElementsInArray = elements[counter];
        }
      
    }
    System.out.println("The largest element in the array is " + largestElementsInArray);
  }



}
