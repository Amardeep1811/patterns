import java.util.Scanner;

class Pattern16{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of rows and cols : ");
        int rowsCols = input.nextInt();

        printPattern(rowsCols);

    }

    static void printPattern(int n){
        for(char i = 'A' ; i < 'A' + n ; i++){
            for (char j = 'A' ; j <= i; j++){
                System.out.print(i);
            }
            System.out.println();
        }
    }

}