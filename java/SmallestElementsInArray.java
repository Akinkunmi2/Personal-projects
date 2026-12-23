import java.util.Arrays;
public class SmallestElementsInArray{
  public static void main(String[] args){ 
    int[] elements = {8,2,48,20,33,15,88};
     int smallestElementsInArray = elements[0];
    for(int counter = 0; counter < elements.length; counter++){
      if(elements[counter] < smallestElementsInArray  ){
        smallestElementsInArray = elements[counter];
        }
      
    }
    System.out.println("The smallest element in the array is " + smallestElementsInArray);
  }



}
