import java.util.Scanner;

class Pattern13{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of rows and cols : ");
        int rowsCols = input.nextInt();

        printPattern(rowsCols);

    }

    static void printPattern(int n){
        int start  = 1;
        for (int i = 1; i<=n ; i++){
            for (int j = 1 ; j <= i ; j++){
                System.out.print(start + " ");
                start++;
            }
            System.out.println();
        }
    }

}