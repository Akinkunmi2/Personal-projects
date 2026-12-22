import java.util.Arrays;
public class CopyingArray{
  public static void main(String[] args){
    int[] numbers = {1,2,3,4,5};
    int[] newArray = new int[numbers.length + numbers.length];
    for(int index = 0; index < numbers.length; index++){
      newArray[index] = numbers[index];
      for(int counter = 0; counter < numbers.length; counter++){
        newArray[counter + numbers.length] = numbers[counter];



}  


}
    System.out.println(Arrays.toString(newArray));


}



}
