class Car {

    private int Model;
    private int year;

    int getModel(){
        return Model;
    }
     int getYear(){
        return year;
    }
    
    void set(int Model,int year){
        this.Model=Model;
        this.year=year;
    }
}
 
class Cardetails extends Car{
    private String carName;

    public String getCarName() {
        return carName;
    }

    public void setCarName(String carName) {
        this.carName = carName;
    }

    public void Display(){
        System.out.println("\n Model:"+getModel()+"\n Year:"+getYear()+"\n Car Brand:"+getCarName());
    }
}

class Luxurycar extends  Car {
    private String carName1;
    
    public String getCarName1(){
        return carName1;
    }
    public void setCarName1(String carName1){
        this.carName1=carName1;
    }

    public void Display2(){
         System.out.println("\n Model:"+getModel()+"\n Year:"+getYear()+"\n Car Brand:"+getCarName1());
        
    }
}


class TheMain{
    public static void main(String[] args) {
        Cardetails obj=new Cardetails();
        obj.set(8, 1987);
        obj.setCarName("Bucati");
        obj.Display();


        Luxurycar obj1=new Luxurycar();
        obj1.set(8, 1987);
        obj1.setCarName1("B M W");
        obj1.Display2();

    }
}


