package demo;

public class Array {
 public static void main(String args[]) {
		int[] Numbers = {1,4,6,8,3,5,3,8};
		String[] Names = {"India","China","USA","Japan"};
		
		for(int num : Numbers) {
			System.out.println(num);
		}
		
		for(int i=0; i<Names.length;i++) {
			System.out.println(Names[i]);

		}
 }

}
