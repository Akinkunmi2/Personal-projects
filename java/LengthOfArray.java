import java.util.Arrays;
import java.util.Scanner;
public class LengthOfArray{
public static void main(String[] args){
Scanner input = new Scanner(System.in);
int count = 0;
for(int index = 0; index < 5; index++){

count++;

}
int[] numbers = new int[count];
int length = numbers.length;
System.out.println(Arrays.toString(numbers));
System.out.println("The length of the array is " + length);


}

}
