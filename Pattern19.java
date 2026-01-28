import java.util.Scanner;

class Pattern19 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of rows and cols : ");
        int rowsCols = input.nextInt();

        printPattern(rowsCols);
    }

    static void printPattern(int n){
        char end = (char)('A' + n -1);
        for(int i = 0 ; i < n ; i++){
            for (char j = (char)( end - i) ; j <= end; j++){
                System.out.print(j);
            }
            System.out.println();

        }
    }
}
