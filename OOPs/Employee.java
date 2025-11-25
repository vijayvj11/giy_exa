 class Employee {
    protected String empName;
    protected int age;
    protected long salary; 
    
    public Employee(String empName,int age,long salary){
        this.empName=empName;
        this.age=age;
        this.salary=salary;
    }
}

class emp extends Employee{
    int id;
    emp(String empName,int age,long salary,int id){
        super(empName, age, salary);
        this.id=id;
    }
    void displayDetails(){
        System.out.println("Employee name:"+empName);
        System.out.println("Employee age:"+age);
        System.out.println("Employee salary:"+salary);
        System.out.println("Employee id:"+id);

    }
}

//class Main{
//    public static void main(String args[]){
//        emp obj=new emp("Ramesh",22,22000,1212);
//        obj.displayDetails();
//    }
//}

