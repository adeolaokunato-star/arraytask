import java.util.Scanner;
public class SuddenArray{
    public static void main(String...args){
        Scanner input = new Scanner(System.in);
        
        int [] array = new int[101];
        
        for(int y = 1; y < array.length; y++){
         
            array[y] = -1;
    }
 int count = 0;
   while(count < 10){
       System.out.println("Enter a number from 10 - 100: ");
       int number = input.nextInt();
       array[number]++;
       count++;
     } 
  

 for(int y = 1; y < array.length; y++){
        
            if (array[y] == 0)
        
            System.out.print(y + " ");
}
}
}

        
