public class LargestAndSecondLargestElementsInArray{
  public static void main(String[] args){
    int[] elementsInArray = {14,281,4,5,31,7,8};
    int largestElementInArray = elementsInArray[0];
    int secondLargestElementInArray = elementsInArray[0];
    for(int index = 0; index < elementsInArray.length; index++){
      if(elementsInArray[index] > largestElementInArray){
        largestElementInArray = elementsInArray[index];
        }
      if(largestElementInArray > secondLargestElementInArray && secondLargestElementInArray > elementsInArray[index]){
          secondLargestElementInArray = elementsInArray[index];
         }
        }
        System.out.println("The Largest elements in the array is " + largestElementInArray);
        System.out.println("The  Second largest elements in the array is " + secondLargestElementInArray);
      }
    }




