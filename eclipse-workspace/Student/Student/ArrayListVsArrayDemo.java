package Student;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;

public class ArrayListVsArrayDemo {

	public static void main(String[] args) {
		Student[] s = {   new Student("S001", "Alice", "Smith", "alice@university.edu", "Computer Science", 3.8, 2),
			    new Student("S002", "Bob", "Anderson", "bob@university.edu", "Mathematics", 3.2, 3),
			    new Student("S003", "Charlie", "Brown", "charlie@university.edu", "Computer Science", 3.9, 1),
			    new Student("S004", "Diana", "Clark", "diana@university.edu", "Biology", 2.9, 4)};
		
		ArrayList<Student> aL = new ArrayList<>(Arrays.asList( new Student("S002", "Bob", "Anderson", "bob@university.edu", "Mathematics", 3.2, 3),
			    new Student("S003", "Charlie", "Brown", "charlie@university.edu", "Computer Science", 3.9, 1),
			    new Student("S004", "Diana", "Clark", "diana@university.edu", "Biology", 2.9, 4)));
		Student resizeS[] = new Student[5];
		for(int i =0;i<s.length;i++) {
			resizeS[i] = s[i];
		}
		for(int i =0;i<resizeS.length;i++) {
			if(resizeS[i] == null) {
				resizeS[i] =  new Student("S004", "Diana", "Clark", "diana@university.edu", "Biology", 2.9, 4);
			}
		} // add manually 
		
		//arrayList - adds it for us
		
		aL.add(new Student()); // internally resize for us...
		aL.remove(new Student());
		
		  int addCount = 10000;
	        int accessCount = 1000;

	        // ==========================
	        // ARRAY TEST
	        // ==========================

	        Student[] studentArray = new Student[addCount];

	        long startArrayAdd = System.nanoTime();

	        for (int i = 0; i < addCount; i++) {
	            studentArray[i] = new Student();
	        }

	        long endArrayAdd = System.nanoTime();
	        long arrayAddTime = endArrayAdd - startArrayAdd;

	        Random random = new Random();

	        long startArrayAccess = System.nanoTime();

	        for (int i = 0; i < accessCount; i++) {
	            int index = random.nextInt(addCount);
	            Student s1 = studentArray[index];
	        }

	        long endArrayAccess = System.nanoTime();
	        long arrayAccessTime = endArrayAccess - startArrayAccess;


	        // ==========================
	        // ARRAYLIST TEST
	        // ==========================

	        ArrayList<Student> studentList = new ArrayList<>();

	        long startListAdd = System.nanoTime();

	        for (int i = 0; i < addCount; i++) {
	            studentList.add(new Student());
	        }

	        long endListAdd = System.nanoTime();
	        long listAddTime = endListAdd - startListAdd;

	        long startListAccess = System.nanoTime();

	        for (int i = 0; i < accessCount; i++) {
	            int index = random.nextInt(addCount);
	            Student s1 = studentList.get(index);
	        }

	        long endListAccess = System.nanoTime();
	        long listAccessTime = endListAccess - startListAccess;


	        // ==========================
	        // PRINT REPORT
	        // ==========================

	        System.out.println("===== PERFORMANCE REPORT =====");
	        System.out.println("Add 10,000 Students:");
	        System.out.println("Array Time:     " + arrayAddTime + " ns");
	        System.out.println("ArrayList Time: " + listAddTime + " ns");

	        System.out.println();
	        System.out.println("Access 1,000 Random Students:");
	        System.out.println("Array Time:     " + arrayAccessTime + " ns");
	        System.out.println("ArrayList Time: " + listAccessTime + " ns");
	    }
	
	
	//use Arrays when i need to manually check something like resizing 
	// use arrayList everytime when i need to add, remove etc.
	
		
		
        
	}


