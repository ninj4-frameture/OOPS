//create a class
class Employee {
    // create my variables
    int empno;
    String name;
    float salary;

    // create a constructor-assign values to the variables
    Employee() {
        System.out.println("********************");
        empno = 101;
        name = "Susan Michaels";
        salary = 5000f;
    }

    // method-display the details
    void displayDetails() {
        System.out.println(empno + " | " + name + " | " + salary);
    }
}

// main class
class Main {
    public static void main(String[] args) {
        // create employee with the constructor
        Employee emp1 = new Employee();
        Employee emp2 = new Employee();
        Employee emp3 = new Employee();
        // execute the classes object
        emp1.displayDetails();
        emp2.displayDetails();
        emp3.displayDetails();
    }
}