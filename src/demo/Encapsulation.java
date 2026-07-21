package demo;

class Trainer {
    private String name;

    public void setName(String fname) {
        this.name = fname;
    }

    public String getName() {
        return name;
    }
}

public class Encapsulation {
	

	    public static void main(String[] args) {
	        Trainer s = new Trainer();

	        s.setName("Guru");

	        System.out.println(s.getName());
	    }
	}

