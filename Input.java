import java.util.Arrays;
import java.util.Scanner;
public class Input{
    public static void main(String[] args){
       matrix();
    }
    public static void matrix(){
        int[][] arr1=new int[5][5];

        try{
            Scanner sc=new Scanner(System.in);
            for(int i=0;i<5;i++){
                for(int j=0;j<5;j++){
                    arr1[i][j]=sc.nextInt();
        
                }
            }
        }
        catch(Exception e){
            System.out.println("error");
        }
        for(int i=0;i<5;i++){
                for(int j=0;j<5;j++){ 
                    System.out.print(arr1[i][j]+" ");
                }
             System.out.println();
        }

    }
    public static void multipleLine(){
        int N=5;
        int[] arr = new int[N];
        try{
        Scanner sc= new Scanner(System.in);
        for(int i=0;i<N;i++){
            arr[i]=sc.nextInt();
        }
        sc.close();
    }
    catch(Exception e){
        System.out.println("error input");
    }
   
     System.out.println(Arrays.toString(arr));
    }
   public static void scan(){
  int a=0;
        String h = null;
        try{
        Scanner s= new Scanner(System.in);
        a=s.nextInt();
            s.nextLine();
            h=s.nextLine();
        s.close();
        }
        catch(Exception e){
            System.out.println("Input error");
            
        }
        System.out.println(a+ " " +h);
    }

}
