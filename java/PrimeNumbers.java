import java.util.Scanner;
public class PrimeNumbers{
public static void main(String[] args){
Scanner input = new Scanner(System.in);
System.out.print("What number do u want to find its prime Number:  ");
int userNumberChoice = input.nextInt();
int counter = 0;
for(int numbers = 1; numbers <= userNumberChoice; numbers++){
  int count = 0;
  for(int divisor = 1; divisor <= numbers; divisor++){
    if(numbers % divisor == 0){
    
        count++;
      }
      
   
}
      if(count == 2){
        System.out.print(numbers + " ");
         counter++;
       }
        
 


}
 //System.out.print("The prime numbers of " + userNumberChoice + "are " +  numbers +  //",");

 System.out.println("\n" + counter);  
        
}

}
