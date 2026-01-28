
import java.util.Scanner;

class Pattern10{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of rows and cols : ");
        int rowsCols = input.nextInt();

        printPattern(rowsCols);

    }

    static void printPattern(int n){
        for (int i = 1 ; i<=2*n-1 ; i++){
            int stars = i;
            if(stars > n) stars = 2*n-i;
            for (int j = 1; j <= stars ; j++){
                System.out.print('*');
            }
            System.out.println();
        }

    }

}