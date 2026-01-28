import java.util.Scanner;

class Pattern5{
    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.print("Enter the no. of rows and cols : ");
    int rowsCols = input.nextInt();

    printPattern(rowsCols);
    
    }
    
    static void printPattern(int n){
        for (int i = n ; i > 0 ;i--){
            for(int j = i; j > 0 ; j--){
                System.out.print("*");
            }
            System.out.print("\n");
        }
    }
}