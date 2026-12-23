import java.util.Arrays;
public class AverageOfDoubleArray{
  public static void main(String[] args){
    double[] numbers = {4.1,2,2.2,3.9,4.5};
     double sum = 0;
     double count = 0;
    for(int index = 0; index < numbers.length; index++){
      sum = sum + numbers[index];
      count ++;
      }
      Double average = sum / count;
      System.out.println("The average of the elements in the array is : " + average);
    }




}
