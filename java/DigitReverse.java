public class DigitReverse{
public static void main(String[] args){
int digit = 200;
int count = 0;
while( digit != 0){
int storeReverseIndex = digit % 10;
digit = digit / 10;
count += 1;
System.out.print(storeReverseIndex);



}

System.out.println();
System.out.println(count);



}



}
