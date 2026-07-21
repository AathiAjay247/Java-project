package demo;

class Student {

    void display() {
        System.out.println("Student is studying.");
    }
}

class CollegeStudent extends Student {

    @Override
    void display() {
        System.out.println("College Student is studying Java.");
    }
}

public class poly_override {

    public static void main(String[] args) {

        Student s = new CollegeStudent();

        s.display();
    }
	
}
