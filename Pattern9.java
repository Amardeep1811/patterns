import java.util.Scanner;

class Pattern9{
    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.print("Enter the no. of rows and cols : ");
    int rowsCols = input.nextInt();

    printPattern(rowsCols);
    
    }
    
    static void printPattern(int n){
        //---upper diamond------
        // main loop
        for (int i = 0 ; i < n ;i++){
            //for space
            
            for(int j = 0; j < n-i-1 ; j++){
                System.out.print(" ");
            }
            
            //for star
            for(int j =0; j< 2*i+1; j++){
                System.out.print("*");
            }
            
            //for space
            
            for(int j = 0; j < n-i-1 ; j++){
                System.out.print(" ");
            }

            System.out.print("\n");
        }

        // -----------lower diamond----------
        for (int i = 0 ; i < n ;i++){
            //for space
            
            for(int j = 0; j < i ; j++){
                System.out.print(" ");
            }
            
            //for star
            for(int j =0; j< 2*n-(2*i+1); j++){
                System.out.print("*");
            }
            
            //for space
            
            for(int j = 0; j < i ; j++){
                System.out.print(" ");
            }

            System.out.println();
        }
    }
    
}