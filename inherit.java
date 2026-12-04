class  inherit {
  static  void display() {
      System.out.println("This is the parent class");
   }    
}
class chinhert extends inherit {
   void show() {
      System.out.println("This is the child class");
   }   
   public static void main(String args[]) {
      chinhert obj = new chinhert();
      obj.show();
      obj.display();
      inherit.display();
   } 
}
