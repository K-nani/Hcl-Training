import java.sql.Date;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class librarymanagement {
    public static void main(String[] args) {
        student b1=new student();
        librarian lib1=new librarian();

        b1.setbooks(1, "Java Programming", 1);
        b1.setstd(1, "John Doe");

         b1.borrowb(1);
        lib1.setdates(1,Date.valueOf("2026-12-03"), Date.valueOf("2026-12-31"));
       
        b1.returnb(1);
        lib1.calculatelatereturn(Date.valueOf("2026-12-31"));

        // b1.borrowb(2);
        // lib1.setdates(2, Date.valueOf("2026-12-03"), Date.valueOf("2026-12-31"));
        
    }
}

class book{
    static int bookid, bookavilb;
    String bookname;

    void setbooks(int bookid, String bookname, int bookavilb){
        this.bookid=bookid;
        this.bookname=bookname;
        this.bookavilb=bookavilb;
    }
}

class student extends book{
    int stdid;String stdname;

    void setstd(int stdid, String stdname){
        this.stdid=stdid;
        this.stdname=stdname;
    }

    int borrowb(int stdid){
        if(bookavilb<=0){
            System.out.println("Book cannot be borrowed.");
            return bookavilb;
        }
        else
            System.out.println("Book borrowed successfully for studentid : " + stdid);
        return bookavilb--;  
    }
     
    int returnb(int stdid){
        System.out.println("Book returned successfully for studentid : " + stdid+"\n");
        return bookavilb++;
    }

}

class librarian extends book{
    Date starDate,endDate,returnDate;

    void setdates(int bookid, Date starDate, Date endDate){
        this.starDate=starDate;
        this.endDate=endDate;
        System.out.println("Book issued on : "+starDate + " and to be returned on : "+endDate +" for bookid : "+bookid+"\n");
    }

    void calculatelatereturn(Date rd){
        returnDate=rd;
        if (returnDate.after(endDate)){
            System.out.println("Book returned late.");
           System.out.println(ChronoUnit.DAYS.between(endDate.toLocalDate(), returnDate.toLocalDate()) * 100 +" Rs fine to be paid.");
        }
        
        else
            System.out.println("Book returned on time.");
    }

    // void bookavailability(){
    //     if (bookavilb<=0) 
    //         System.out.println("Book unavailable. "+bookavilb);
        
    //     else
    //         System.out.println("Book available."+bookavilb);
    // }
}