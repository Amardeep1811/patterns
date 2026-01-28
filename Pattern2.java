import java.util.Scanner;
class Pattern2 {
    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.print("Enter the no. of rows and cols : ");
    int rowsCols = input.nextInt();

    printPattern(rowsCols);
    
    }
    
    static void printPattern(int n){
        for (int i = 0 ; i < n ;i++){
            for(int j = 0; j <= i ; j++){
                System.out.print("*");
            }
            System.out.print("\n");
        }
    }
}

