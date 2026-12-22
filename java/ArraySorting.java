import java.util.Arrays;
public class ArraySorting{
public static void main(String[] main){
int[] evenNumbers = {2,34,6,12,10};
int[] oddNumbers = {1,5,87,7,9,25};
int lengthOfEvenNumbers = evenNumbers.length;
int lengthOfOddNumbers = oddNumbers.length;
int totalLength = lengthOfEvenNumbers + lengthOfOddNumbers;
int[] arraySorting = new int[totalLength];
for(int index  = 0; index < lengthOfEvenNumbers; index++){
  arraySorting[index] = evenNumbers[index];

  for(int count = 0; count < lengthOfOddNumbers; count++){
    arraySorting[lengthOfEvenNumbers + count] = oddNumbers[count];
}
}


for(int position = 0; position < totalLength; position++){
  for(int swapIndex = position + 1 ; swapIndex < totalLength; swapIndex++ ){
    if(arraySorting[position] > arraySorting[swapIndex]){
      int temp = arraySorting[position];
      arraySorting[position] = arraySorting[swapIndex];
      arraySorting[swapIndex] = temp;
      
    
   
}
     
}
      

}

System.out.print(Arrays.toString(arraySorting));
  



}

}
