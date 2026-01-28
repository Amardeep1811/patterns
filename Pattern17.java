import java.util.Scanner;

class Pattern17{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of rows and cols : ");
        int rowsCols = input.nextInt();

        printPattern(rowsCols);

    }

    static void printPattern(int n){
        for(int i = 0 ; i < n ; i++){
            char ch = 'A';
            int breakpoint = (2*i+1)/2;

            //for spaces 
            for (int j = 0 ; j < n-i-1 ; j++){
                System.out.print(" ");
            }


            //for ch
            for (int j = 0 ; j < 2*i+1  ; j++){
                System.out.print(ch);
                if (j>= breakpoint) {
                    ch--;
                }else {
                    ch++;
                }
            }

            //for spaces 
            for (int j = 0 ; j < n-i-1 ; j++){
                System.out.print(" ");
            }

            System.out.println();
        }
    }

}