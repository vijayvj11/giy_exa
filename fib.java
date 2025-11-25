import java.util.Scanner;
class fi{
public static void main(String a[]) {
Scanner s=new Scanner(System.in);
int n=s.nextInt();
int fib=1;
for(int i=1;i<=n;i++) {
	fib=fib*i;
}
	System.out.print(fib);
}
}