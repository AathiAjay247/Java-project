package demo;


abstract class Employee {

    // Abstract method
    abstract void work();

    // Concrete method
    void company() {
        System.out.println("Company: ABC Technologies");
    }
}

class SoftwareEngineer extends Employee {

    @Override
    void work() {
        System.out.println("Employee is developing Java applications.");
    }
}


public class Abstract {

    public static void main(String[] args) {

        SoftwareEngineer emp = new SoftwareEngineer();

        emp.work();
        emp.company();
    }
	
}
