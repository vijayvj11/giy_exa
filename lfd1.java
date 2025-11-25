
class ed{
    public static int fd(int n){
        while(n>=10)
        n/=10;
        return n;
    }
    public static int ld(int n){
        return n%10;
    }
    public static void main(String[] args) {
        int n=123455;
        System.err.println(fd(n)+" "+ld(n));
    }
}
