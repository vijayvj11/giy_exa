
class Main1 {
     protected int a;
    protected int b;
    Main1(int a,int b){
        this.a=a;
        this.b=b;
    }
}
    class Child extends Main1{
        int c;
        Child(int a,int b,int c){
            super(a,b);
            this.c=c;
        }
        public void getter(){
        System.out.println(a+b+c);
        System.out.println(a-b+c);
        System.out.println(a*b*c);
        System.out.println(a/b+c);
    }
    
    public static void main(String[] args) {
        Child obj=new Child(2,3,4);
        obj.getter();
        Child obj1=new Child(2,6,5);
        obj1.getter();
    }
}
