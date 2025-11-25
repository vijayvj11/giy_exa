public class patterns {
    public static void main(String args[]){
        pattern4(5);
            }
    public static void pattern1(int rows){
       for(int i=1;i<rows;i++){             // square pattern
            for(int j=1;j<rows;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void pattern2(int rows){
        for(int i=1;i<=rows;i++){             // triangle pattern
             for(int j=1;j<=i;j++){
                 System.out.print("*");
             }
             System.out.println();
         }
     }
     public static void pattern3(int rows){
        for(int i=1;i<=rows;i++){             // reverse triangle pattern
             for(int j=1;j<=rows-i+1;j++){
                 System.out.print("* ");
             }
             System.out.println();
         }
     }
     public static void pattern4(int rows){
        int n=1;
        for(int i=1;i<=rows;i++){             // floyd pattern
             for(int j=1;j<=i;j++){
                 System.out.print(n+" ");
                n++; 
             }
             System.out.println();
         }
     }
     public static void pattern5(int rows){
        for(int i=1;i<=rows;i++){             // no.s pattern
             for(int j=1;j<=i;j++){
                 System.out.print(j );
             }
             System.out.println();
         }
     }
     public static void pattern6(int rows){
        char n='A';
        for(int i=1;i<rows;i++){             // Alphabet pattern
             for(int j=1;j<=i;j++){
                 System.out.print(n+" ");
                 n++;
             }
             System.out.println();
         }
     }  
     public static void pattern7(int rows){
        for(int i=1;i<=rows;i++){             // binary triangle pattern
             for(int j=1;j<=i;j++){
                 System.out.print((i+j)%2); 
             }
             System.out.println();
         }
     }
     public static void pattern8(int rows){
        for(int i=0;i<=rows;i++){             // pyramid pattern
             for(int j=0;j<=rows-i;j++){
                 System.out.print(" ");
             }
             for(int k=0;k<i;k++){
             System.out.print("*");
             }
             System.out.println();
         }
         
     }
}
