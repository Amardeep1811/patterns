import java.util.Scanner;

class Pattern15{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of rows and cols : ");
        int rowsCols = input.nextInt();

        printPattern(rowsCols);

    }

    static void printPattern(int n){
        for(int i = 1 ; i <= n ; i++){
            for (char j = 'A'; j < 'A' + (n-i+1) ; j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }

}