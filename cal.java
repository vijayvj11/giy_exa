import java.util.Scanner;
class cal{
public static void main(String args[]){
try (Scanner sc = new Scanner(System.in)) {
    int i=sc.nextInt();
    Scanner s=new Scanner(System.in);
    int j=s.nextInt();
    int y=i+j;
    System.out.println(y);
}
}
}

