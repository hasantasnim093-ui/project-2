package Student;

import java.util.ArrayList;
import java.util.Iterator;

public class EnrollmentManager {

	
private	ArrayList<Enrollment> enrollments;

EnrollmentManager(){
	enrollments = new ArrayList<>();
}
	

public void enrollStudent(String studentId, String courseCode, String semester, String grade) {
	Enrollment a =new Enrollment(studentId, courseCode, semester,grade);
	enrollments.add(a);
}
public boolean dropEnrollment(String enrollmentId) {
	Iterator<Enrollment> it = enrollments.iterator();
	Boolean found = false;
	
	while(it.hasNext()) {
 Enrollment element = it.next();
		
 if(element.getEnrollmentId().equalsIgnoreCase(enrollmentId)) {
	 it.remove(); found = true;
 }
	
	}
	return found;
	
}

Enrollment findEnrollment(String enrollmentId) {
	Iterator<Enrollment> it = enrollments.iterator();
	
	
	while(it.hasNext()) {
 Enrollment element = it.next();
		
 if(element.getEnrollmentId().equalsIgnoreCase(enrollmentId)) {
	 return element;
 }
	
	}
	
	
	return null;
	
						
}

ArrayList<Enrollment> getEnrollmentsByStudent(String studentId){
	ArrayList<Enrollment> a = new ArrayList<>();
	
	Iterator<Enrollment> it = enrollments.iterator();
	
	
	while(it.hasNext()) {
 Enrollment element = it.next();
		
 if(element.getStudentId().equalsIgnoreCase(studentId)) {
	 a.add(element);
 }
	
	}
	
	return a;

	
}

public void assignGrade(String enrollmentId, String grade) {
	
	Iterator<Enrollment> it = enrollments.iterator();
	
	
	while(it.hasNext()) {
 Enrollment element = it.next();
		
 if(element.getEnrollmentId().equalsIgnoreCase(enrollmentId)) {
	 element.setGrade(grade);
	 return;
 }
	
	}
	
}
double calculateStudentGpa(String studentId) {
	double totalPoints=0.0; int totalCREDITS = 0;
	
	for(Enrollment a:enrollments) {
	
		if(a.getStudentId().equalsIgnoreCase(studentId)) {
		    if(a.getGrade() != null) {
		    	totalPoints += a.getGradePoints() * a.getCreditHours();
		    	totalCREDITS = a.getCreditHours();
		    }
			
			
			
			
		   
		}
		
	}
	
	
	if(totalCREDITS == 0) {
		return 0.0;
	}
	
	
	
	return totalPoints/totalCREDITS;
}

public ArrayList<String> getStudentsInCourse(String courseCode){
	ArrayList<String> newList = new ArrayList<>();
	
Iterator<Enrollment> it = enrollments.iterator();
	
	
	while(it.hasNext()) {
 Enrollment element = it.next();
		
 if(element.getCourseCode().equalsIgnoreCase(courseCode)) {
	 newList.add(element.getStudentId());
	 
 }
	
	}
	
	return newList;
	
	
	
}
public int getEnrollmentCount(String courseCode) {
	
int count=0;	
	
Iterator<Enrollment> it = enrollments.iterator();
	
	
	while(it.hasNext()) {
 Enrollment element = it.next();
		
 if(element.getCourseCode().equalsIgnoreCase(courseCode)) {
	 count++;
	 
 }
	
	}
	
	return count;
	
	
	
}

void printAllEnrollments() {
	for(Enrollment a: enrollments) {
		System.out.println(a.toString());
	}
	
}
	
	
	
	
	
	
	
	
	
}
