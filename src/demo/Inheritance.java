package demo;

class Animal {
    void sound() {
        System.out.println("Animal makes sound");
    }
}

class Dog extends Animal {
    void bark() {
        System.out.println("Dog barks");
    }
}

class Cat extends Animal{
	void meow() {
        System.out.println("Cat Meow");

	}
}

public class Inheritance {

	    public static void main(String[] args) {
	        Dog d = new Dog();
            Cat c = new Cat();
            
	        d.sound();
	        d.bark();
	        
	        c.meow();
	    }
	}

