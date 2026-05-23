public class Employee {
    int empno;
    String name;
    float salary;

    Employee(){
        System.out.println("*****");
            empno = 101;
            name = "Ally";
            salary = 5000f;
   }

   void displayDetails(){
    System.out.println(empno + "|"+ name + "|" + salary);
   }
}
