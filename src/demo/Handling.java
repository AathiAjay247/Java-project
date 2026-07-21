package demo;

import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;
import java.io.IOException;


public class Handling {
	   public static void main(String[] args)throws IOException{

	        File file=new File("Colleges.txt");

	        if(file.createNewFile()){

	            System.out.println("File Created");
	        }
	        
	        FileWriter writer=new FileWriter("colleges.txt");

	        writer.write("Welcome to Colleges File");

	        writer.close();
	        
	        //Read File
	        
	        File filer=new File("colleges.txt");

	        Scanner scan=new Scanner(filer);

	        while(scan.hasNextLine()){

	            System.out.println(scan.nextLine());

	        }

	        scan.close();

	        
}
	   
}