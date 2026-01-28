import java.util.Scanner;

class Pattern22{
    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.print("Enter the no. of rows and cols : ");
    int rowsCols = input.nextInt();

    printPattern(rowsCols);
    
    }
    
    static void printPattern(int n){
        for(int i = 0 ; i < 2*n-1; i++){
            for(int j = 0 ; j < 2*n -1 ; j++){
                int top = i;
                int bottom = (2*n-2)-i;
                int left = j;
                int right = (2*n - 2) - j;

                int minDist = Math.min(Math.min(top,bottom) , Math.min(left,right));
                System.out.print(n-minDist + " ");
            }
            System.out.println();
        }
        }
    
}