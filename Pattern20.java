import java.util.Scanner;

class Pattern20{
    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.print("Enter the no. of rows and cols : ");
    int rowsCols = input.nextInt();

    printPattern(rowsCols);
    
    }
    
    static void printPattern(int n){
        int iniSpace = 2*n-2;
        for (int i = 1 ;i <= 2*n-1 ; i++){
            int stars = i;
            if (i>n) stars = 2*n-i;
            for (int j = 0 ; j < stars ; j++){
                System.out.print("*");
            }

            for (int j = 0 ; j < iniSpace; j++){
                System.out.print(" ");
            }

            for (int j = 0 ; j < stars ; j++){
                System.out.print("*");
            }
            if (i<n){
                iniSpace -= 2;
            }else{
                iniSpace += 2;
            }

            System.out.println();
        }
    }
    
}