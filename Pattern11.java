import java.util.Scanner;

class Pattern11{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of rows and cols : ");
        int rowsCols = input.nextInt();

        printPattern(rowsCols);

    }

    static void printPattern(int n){
        int start  = 1;
        for (int i = 0 ; i < n ; i++){
            if (i % 2 == 0){
                start = 1;
            }else {
                start = 0;
            }
            for (int j = 0; j <= i ; j++){
                System.out.print(start);
                start = 1-start;
            }
            System.out.println();
        }
    }

}