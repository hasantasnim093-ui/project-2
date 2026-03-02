package Student;

import java.util.ArrayList;
import java.util.Iterator;

class shape<t>{
	double width; double hieght;
	
	shape(double width, double hieght){
		this.width = width; this.hieght = hieght;
	}
	
	double  area(){
		return width*hieght;
	}
	
	
	
	
}





public class Main {

	public static void main(String[] args) {
		
		
		//Course a = new Course();
		
		ArrayList<String> a = new ArrayList<>();
		a.add("milk tea");
		a.add("tea"); a.add("speghetti");
		
		Iterator it = a.iterator();
		while(it.hasNext()) {
			String element = (String) it.next();
			System.out.println(element);
		}
		
		
		
		

	}

}
