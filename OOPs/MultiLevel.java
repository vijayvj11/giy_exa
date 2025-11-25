public class MultiLevel  {
    protected int id;
    protected int age;
    protected int studying;

    public MultiLevel(int id,int age,int studying) {
        this.id=id;
        this.age=age;
        this.studying=studying;
    }
    public void DisplayStudents(){
        System.out.println("Inside Grand Parent Class \n");
    }
}

class details extends MultiLevel{
    String Name;
    public details(int id,int age,int studying, String Name) {
        super(id, age, studying);
        this.Name=Name;
    }
    public void DisplayStudents1(){
          System.out.println("Inside Parent Class");
    }

}

class studentDetails extends details{

    public studentDetails(int id,int age,int studying, String Name){
        super(id, age, studying, Name);
    }
   public void displayStudentDetails() {
    System.out.println("\n Student ID: " + id  + "\n Age: " + age + " \n Class: " + studying + " \n Name: " + Name);
   }

    public static void main(String[] args) {
        studentDetails obj=new studentDetails(12121, 13, 10, "Mahesh Babu");
        obj.DisplayStudents();
        obj.DisplayStudents1();
        obj.displayStudentDetails();
    }
}


