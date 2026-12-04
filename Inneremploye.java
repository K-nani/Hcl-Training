abstract class employe {
    private String empname;
    private int empid;
    double salary;
    void setempdetails(String empname,int empid){
            this.empname=empname;
            this.empid=empid;
    }

    abstract double calcsalary();

    void getsalary(){
        System.out.println("employee id :"+empid+"\nemployee name : "+empname);
        this.salary=calcsalary();
        System.out.println("Salary : "+salary+"\n");
    }
}

 class fulltime_emp extends employe{
    
    @Override 
    double calcsalary(){
        return 30*1000;
    }    
}

class parttime_emp extends employe{
    @Override 
    double calcsalary(){
        return 12*500;
    }
}

class Main{
    public static void main(String[] args) {
        employe femp=new fulltime_emp();
        employe pemp=new parttime_emp();
        
        femp.setempdetails("ravi", 101);
        femp.getsalary();

        pemp.setempdetails("siva", 201);
        pemp.getsalary();
    }
}