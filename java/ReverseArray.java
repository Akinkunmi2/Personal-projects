import java.util.Arrays;
public class ReverseArray{
  public static void main(String[] main){
    int[] numbers = {1,2,6,7,9,20};
    int[] newArray = new int[numbers.length];
    for(int index = numbers.length - 1; index >= 0; index--){
      newArray[index] = numbers[index];
    
}
  System.out.println(Arrays.toString(newArray));


  


}
}
