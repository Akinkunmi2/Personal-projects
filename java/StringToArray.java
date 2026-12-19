import java.util.Arrays;
public class StringToArray{ 
public static  String[] newArray(String simpleSentence){
int length = simpleSentence.length();
String empty = "";
int count = 0;
String[] array = new String[length];
for(int index = 0; index < length; index ++){
	if(simpleSentence.charAt(index) != 040){
		empty = empty + simpleSentence.charAt(index);
}
else if (simpleSentence.charAt(index) == 040){
array[count] = empty;
count ++;
empty = "";



}
}
if(empty  != ""){
  array[count]= empty;
    count ++;
		
	}
 



	return Arrays.copyOf(array, count);


}

public static void main(String[] args){
String simpleSentence = "I love you";
System.out.print(Arrays.toString(newArray(simpleSentence)));
}
}
