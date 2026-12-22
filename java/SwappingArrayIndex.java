import java.util.Arrays;
public class SwappingArrayIndex{
  public static void main(String[] args){
    
    int[] numbers = {21,2,4,68};
    
    
    for(int index = 0; index < numbers.length; index++){
      for( int swapIndex = numbers.length  - 1; swapIndex < numbers.length; swapIndex++){
          if(index == 0){
        int temp = numbers[0];
        numbers[0] = numbers[numbers.length - 1];
        numbers[numbers.length - 1] = temp;
        
}
}
        
}
      System.out.println(Arrays.toString(numbers));



}
}


