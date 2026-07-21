package demo;
import java.util.ArrayList;


public class ArratLists {
  public static void main(String[] args) {
	  
//	  int[] Numbers = {1,3,5,7};
	  
	  ArrayList<String> Cars = new ArrayList<>();
	  
	  // Add Method .add()
	  Cars.add("BMW"); //0
	  Cars.add("Audi"); //1
	  Cars.add("RR");


//	  Cars.remove(1);
	  
	  Cars.remove(0);
	  
//	  .set(index, "newvalue")
	   Cars.set(0, "HM");
	  
//	  .get(index)
	   Cars.get(0);
//	  .contains("value")
	   Cars.contains("");
//	  .clear() - Clear the entire Array Listz
//	  .size() - Show the count of the Array List
	  
	  
	  
	  
	  System.out.println(Cars);
	  
	  
  }
}
