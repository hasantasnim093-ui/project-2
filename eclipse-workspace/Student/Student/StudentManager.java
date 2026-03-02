package Student;

import java.util.ArrayList;
import java.util.Iterator;

public class StudentManager {
	ArrayList<Student> students;
	
	
	
	
	StudentManager(){
	students = new ArrayList<Student>();
	}
	
	
	
	
	
	void addStudent(Student student) {

		
		students.add(student);
		
		
		
	}
	boolean removeStudent(String studentId) {
		boolean found = false;
	Iterator<Student> it = students.iterator();
	
	
	
	while(it.hasNext()) {
		Student element = it.next();
		
		
		
		if(element.getStudentId().equalsIgnoreCase(studentId)) {
		     
			it.remove();
		    found = true; 
		    break;
		    
		}

	}
	
	return found;
	
	
	
	}
	Student findStudent(String studentId) {
		Iterator<Student> it = students.iterator();
		
		
		
		while(it.hasNext()) {
			Student element = it.next();
			
			
			
			if(element.getStudentId().equalsIgnoreCase(studentId)) {
			     
				
			  return element;
			
			    
			}

		}
		return null;
	}
	ArrayList<Student> getStudentsByMajor(String major){
		ArrayList<Student> newList = new ArrayList<>();
		
	Iterator<Student> it = students.iterator();
		
		
		
		while(it.hasNext()) {
			Student element = it.next();
			
			
			
			if(element.getStudentId().equalsIgnoreCase(major)) {
			     
				
			 newList.add(element);
			
			    
			}

		}
		
		return newList;
		
		
	}
	ArrayList<Student> getStudentsByYear(int year){
		ArrayList<Student> newList = new ArrayList<>();
		
		Iterator<Student> it = students.iterator();
			
			
			
			while(it.hasNext()) {
				Student element = it.next();
				
				
				
				if(element.getYear()== year) {
				     
					
				 newList.add(element);
				
				    
				}

			}
			
			return newList;
			
	}
	ArrayList<Student> getHonorStudents(double minGpa){
	ArrayList<Student> newList = new ArrayList<>();
		
		Iterator<Student> it = students.iterator();
			
			
			
			while(it.hasNext()) {
				Student element = it.next();
				
				
				
				if(element.getGpa()== minGpa) {
				     
					
				 newList.add(element);
				
				    
				}

			}
			
			return newList;
			
	}
	double getAverageGpa1() {
		double total=0.0;
		
		for(Student a :students) {
			total += a.getGpa();
		}
		
		return total/students.size();

	}
	double getAverageGpaByMajor(String major) {

		ArrayList<Student> a =new ArrayList<>();
		Iterator<Student> it = students.iterator();
		double total=0.0;	
			
			
			while(it.hasNext()) {
				Student element = it.next();
				
				
				
				if(element.getMajor().equalsIgnoreCase(major)) {
				     
					total+=element.getGpa();
				     a.add(element);
				
				    
				}

			}
			
			if(a.size() ==0) {
				return 0.0;
			}
			
			return total/a.size();
			
			
			
			
			
			
			
			
			
			
	}
	
	void printAllStudents() {
		for(Student a:  students) {
			System.out.println(a.getFullName() + " "+ a.getEmail() + " "
					+ a.getGpa() + " "+ a.getMajor() + " "+ a.getStudentId() + " " 
					+ a.getYear() + " "
					
					
					
					
					);
		}
	}
	int getTotalStudents() {
		return students.size();
	}
	
	ArrayList<String> getAllMajors(){
		
		ArrayList<String> getMajors = new ArrayList<>();
		
		
		
		for(Student a : students) {
			if(getMajors.contains(a.getMajor())) {
				getMajors.add(a.getMajor());
			}
		}
		
		
		return getMajors;
	}
	ArrayList<Double> getAllGpa(){
		ArrayList<Double> a = new ArrayList<>();
		
		for(Student b: students) {
			a.add(b.getGpa());
		}
		
		return a;
		
		
	}
	
	ArrayList<Double> sortGpa_BubbleSort(){
		ArrayList<Double> gpaList = getAllGpa();
		for(int i=0;i<gpaList.size()-1;i++) {
			for(int j=0;j< gpaList.size()-i-1;j++) {
				if(gpaList.get(j)>gpaList.get(j+1)) {
					Double temp = gpaList.get(j);	
					gpaList.set(j , gpaList.get(j+1));
					gpaList.set(j+1, temp);
					
					
				}
				
		}
			
			
		}
		
		return gpaList;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
