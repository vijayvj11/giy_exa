
class Main {
    public static void main(String[] args) {
        int a=220;
        int b=284;
        if(sumd(a)==b && sumd(b)==a){
        System.out.println("amicable");
        }
        else{
           System.out.println("not amicable"); 
        }
    }
    public static int sumd(int n){
        int sum=0;
        for(int i=1;i<n;i++){
            if(n%i == 0)
                sum+=i;
        }
        return sum;
    }
    
}