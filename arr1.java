class arr1{
    public int a1(int[] ar){
        int result=0;
        for(int i=0;i<ar.length;i++){
            result+=ar[i];
        }  
        return result;
    }
    public int a2(int[] ar){
            int result=0;
            for(int i=0;i<ar.length;i++){
                result-=ar[i];
            }  
            return result;
        }
        public int a3(int[] ar){
            int result=1;
            for(int i=1;i<ar.length;i++){
                result*=ar[i];
            }  
            return result;
        }
    public static void main(String[] args) {
        arr1 a=new arr1();
        int b=a.a3(new int[]{1,2,3,4,5,6,8});
        System.out.println(b);
    }
}
    
