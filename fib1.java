public class fib1{
    public static int fib(int n){
            int f=1;
            for(int i=1;i<=n;i++){
                f*=i;}
            return f;
        }
        public static void main(String args[]){
            System.out.println(fib(3)+"  "+fib(8));
    }
}
