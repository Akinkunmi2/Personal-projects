import java.util.Arrays;
import java.util.Scanner;
public class DoubleArray{

public static void main(String[] args){
Scanner input = new Scanner(System.in);

double[] elementsContainer = new double[5];


int length = elementsContainer.length;
for(int index = 0; index < 5; index++){
  System.out.print("Enter a number with a decimal point: ");

double number = input.nextDouble();
    elementsContainer[index] = number;

}

  System.out.print(Arrays.toString(elementsContainer));
}
}
