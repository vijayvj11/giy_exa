class hi{
    int no;
    hi(int no){
        this.no=no;
    }
    @Override
      public String toString() {
      return "hi: " + no;
}
}


public class main1{
    public static void main(String[] args){
        hi[] he =new hi[4];
        he[0]=new hi(1);
        he[1]=new hi(1);
        he[2]=new hi(1);
        he[3]=new hi(1);
        for(int i=0;i<he.length;i++){
            System.out.println(he[i]);
        }
    }
}