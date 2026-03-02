package Student;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;

public class ArrayListOperationsDemo {

	  public static void main(String[] args) {
		  
		  
//1.		  
	Student a[] ={ new Student(), new Student()   };
		

ArrayList<Student> newList = new ArrayList<Student>(Arrays.asList(a));
System.out.println(newList.add(new Student())); // return true

System.out.println(newList.remove(new Student())); 	

//2.
ArrayList<Student> aList = new ArrayList<>();

Student s[] = aList.toArray(new Student[5]);
	s[0]= new Student();s[1]= new Student();
for(int i =0;i<s.length;i++) {
	System.out.println(s[i]);
}

 // 3. 
ArrayList<Student> list_three = new ArrayList<>();
list_three.add(new Student());list_three.add(new Student());list_three.add(new Student());list_three.add(new Student());
ArrayList<Student> subList = new ArrayList<>(list_three.subList(0, 2));
System.out.println("before chanhge with subList: "+ list_three);
subList.remove(new Student());
System.out.println("after change with sublist: "+ subList);

// 4.
ArrayList<Student> a1 = new ArrayList<>(Arrays.asList(
	    new Student("S001", "Alice", "Smith", "alice@university.edu", "Computer Science", 3.8, 2),
	    new Student("S002", "Bob", "Anderson", "bob@university.edu", "Mathematics", 3.2, 3),
	    new Student("S003", "Charlie", "Brown", "charlie@university.edu", "Computer Science", 3.9, 1),
	    new Student("S004", "Diana", "Clark", "diana@university.edu", "Biology", 2.9, 4),
	    new Student("S005", "Ethan", "Williams", "ethan@university.edu", "Physics", 3.5, 2),
	    new Student("S006", "Fiona", "Davis", "fiona@university.edu", "Mathematics", 4.0, 3),
	    new Student("S007", "George", "Miller", "george@university.edu", "Chemistry", 2.7, 1)
	));

StudentManager sm = new StudentManager();

sm.addStudent( new Student("S001", "Alice", "Smith", "alice@university.edu", "Computer Science", 3.8, 2));
sm.addStudent(new Student("S002", "Bob", "Anderson", "bob@university.edu", "Mathematics", 3.2, 3));
sm.addStudent(  new Student("S003", "Charlie", "Brown", "charlie@university.edu", "Computer Science", 3.9, 1));
sm.addStudent( new Student("S004", "Diana", "Clark", "diana@university.edu", "Biology", 2.9, 4));
sm.addStudent( new Student("S005", "Ethan", "Williams", "ethan@university.edu", "Physics", 3.5, 2));
sm.addStudent(new Student());
sm.sortGpa_BubbleSort();


Collections.sort(a1, new Comparator<Student>() { // review again
    @Override
    public int compare(Student s1, Student s2) {
        return s1.getLastName().compareToIgnoreCase(s2.getLastName());
    }
});

Student target =  new Student("S001", "Alice", "Smith", "alice@university.edu", "Computer Science", 3.8, 2);

int lastNameCompare =Collections.binarySearch(a1, target, new Comparator<Student>() {
	
	
	public int compare(Student s1 , Student s2) {
		return s1.getLastName().compareToIgnoreCase(s2.getLastName());
	}
	
});

if(lastNameCompare >= 0) {
	System.out.println("index found at: "+ lastNameCompare);
	
}else {
	System.out.println("index not found");
}













}
}