import java.util.Scanner;

class Pattern12{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of rows and cols : ");
        int rowsCols = input.nextInt();

        printPattern(rowsCols);

    }

    static void printPattern(int n){
        int iniSpace = 2*(n-1);
        for(int i = 1 ; i <= n ; i++){
            // for numbers 
            for (int j = 1 ; j <= i ; j++){
                System.out.print(j);
            }

            //for spaces 
            for(int j = 0; j < iniSpace ; j++){
                System.out.print(" ");
            }

            for (int j = i ; j >= 1 ; j--){
                System.out.print(j);
            }

            System.out.println();
            iniSpace = iniSpace - 2;
        }    
    }

}