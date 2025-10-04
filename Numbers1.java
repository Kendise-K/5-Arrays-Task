import java.util.Scanner;
import java.util.Arrays;
public class Numbers1 {
    public static void main(String[]args){
        Scanner scanner = new Scanner(System.in);
        int[] numbers = {2,5,8,3,4,6,10,15,20,1,11};
        System.out.println("Enter a number that you want to look for:");
        int num = scanner.nextInt();
        int count = 0;
        for(int i=0; i <numbers.length;i++){
            if (numbers[i] ==  num){
                System.out.println("The number is at index : " + i);
                break;
            }
            else{
                count += 1;
                
            }
            if( count == numbers.length){
                System.out.println("The number was not found");
            }
        }

        // Task 2: Swapping two values in an array
        int temporary = numbers[1];
        numbers[1]=numbers[5];
        numbers[5]=temporary;
        for(int i=0;i<numbers.length;i++){
            System.out.print(numbers[i] + " ");
            

        }
        System.out.println(" ");

        // Task 3: Sorting an array in ascending and descending order
        
        for (int i =0;i< numbers.length-1; i++){
            for(int j=0;j< numbers.length-1;j++){
                if (numbers[j]>numbers[j+1]){
                    int temp = numbers[j];
                    numbers[j]=numbers[j+1];
                    numbers[j+1]= temp;

                }

            }
        }
        System.out.println("Ascending order: "+Arrays.toString(numbers));
        
        int i;
        for ( i =0;i< numbers.length-1; i++){
            for(int j=0;j< numbers.length-1;j++){
                if (numbers[j]<numbers[j+1]){
                    int temp = numbers[j];
                    numbers[j]=numbers[j+1];
                    numbers[j+1]= temp;

                }

            }
        }

        // Task 4: Linear Search
        System.out.println("Descending order: "+ Arrays.toString(numbers));

        System.out.println("Enter a number that you want to look for:");
        int number = scanner.nextInt();
        for( i=0; i <numbers.length;i++){
            if (numbers[i] ==  number){
                System.out.println("The number is at index : " + i);
                break;
            }
                
            }

        if (i ==  numbers.length){
        System.out.println("Number not found");}

        // Task 5: Binary search
        int left = 0;
        int right = numbers.length-1;
        System.out.print("Enter the number you want to look for: ");
        int num2 = scanner.nextInt();

        while (left<=right){
            int middle = ((left + right) /2);
            if(numbers[middle]==num2){
                System.out.println("The number is at index "+ middle);
                break;
            }
            else if (numbers[middle]<num2){
                left = middle + 1;
            }
            else{
                right = middle-1;
    
            }
            if (left>right){
                System.out.println("Number not found");
        }
    }



        scanner.close();

    }

}
    

