import java.util.Arrays;
public class ArraySize{
  public static void main(String[] args){
    int[]  arraySize = new int[20];
    for(int index = 0; index < arraySize.length; index++){
      
      arraySize[index] = arraySize[index] +( index  + 1);



}
    System.out.print(Arrays.toString(arraySize));


}




}
