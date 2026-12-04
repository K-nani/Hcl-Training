package employee_record_management;
import java.util.HashMap;

public class Main1 {
    public static void main(String[] args) {
    employee emp=new employee();
    emp.setempdata(1,"John","s/w");
    emp.setempdata(2,"siva","ai engineer");
    
    emp.updateempdata(3, "vaibhav & fullstack");

    emp.getempdata(1);

    emp.deleteempdata(1);
    System.out.println("\nemployee data : "+employee.empdata.keySet()+ " , "+employee.empdata.values());
  }
}
class employee{

    private int empid; String empname,dept;
   static HashMap<Integer,String> empdata=new HashMap<>();

    void setempdata(int empid,String empname,String dept){
        this.empid=empid;
        this.empname=empname;
        this.dept=dept;
        empdata.put(empid,empname+" & "+dept);
    }

    void getempdata(int empid){
        if(empdata.containsKey(empid)){
            System.out.println("\nEmployee ID: "+empid+" Employee Name and Department: "+empdata.get(empid));
        }
        else{
            System.out.println("\nEmployee not found");
        }
    }

    void updateempdata(int id , String updata){
        if(empdata.containsKey(id))
            empdata.replace(id,updata);
        else
            System.out.println("\nemployee data not found to update.");
    }

    // void deleteempdata(int id){
    //     if(empdata.containsKey(id))
    //         empdata.remove(id);
    //     else
    //         System.out.println("\nemployee data not found to delete.");
    // }
}
