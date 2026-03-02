package Student;

import java.util.ArrayList;   
import java.util.Iterator;

public class CourseManager {

	
	ArrayList<Course> courses;
	
	CourseManager(){
		courses = new ArrayList<>();
	}
	
	
	public void addCourse(Course course) {
	      if(!(course == null)) {
	    	 courses.add(course);
	      }
	}

	Course findCourse(String courseCode) {
		Iterator<Course> it = courses.iterator();
		while(it.hasNext()) {
			Course element = it.next();
			
			if(element.getCourseCode().equalsIgnoreCase(courseCode)) {
				return element;
			}
			
			
		}
		return null;
		
	}
	
	ArrayList<Course> getCoursesByInstructor(String instructor){
		ArrayList<Course> newList = new ArrayList<>();
		Iterator<Course> it = courses.iterator();
		while(it.hasNext()) {
			Course element = it.next();
			
			if(element.getInstructor().equalsIgnoreCase(instructor)) {
				newList.add(element);
			}
			
			
		}
		return newList;
		
	}
	
	ArrayList<Course> getAvailableCourses(String studentId, StudentManager studentManager, EnrollmentManager enrollmentManager){
		ArrayList<Course> newList = new ArrayList<>();
	ArrayList<Enrollment> getStudentEnrollment = enrollmentManager.getEnrollmentsByStudent(studentId);
	
	
	
	for(Course course : courses) {
		Boolean takingCourse = false;
		
		for(Enrollment a: getStudentEnrollment) {
			if(a.getCourseCode().equalsIgnoreCase(course.getCourseCode())) {
				takingCourse = true;
				break;
			}
		}
		
		if(takingCourse== true) {
			continue;
		}
		
		Boolean takingPreReq=true;
		
		for(String preReq: course.getPrerequisites()) {
			
			Boolean takingAndPassedPreReq = false;
			
			for(Enrollment a: getStudentEnrollment) {
				if(a.getCourseCode().equalsIgnoreCase(preReq) && a.isPassing()) {
					takingAndPassedPreReq = true;
					break;
				}
			}
			
			
			if(takingAndPassedPreReq == false) {
				takingPreReq = false;
			}
			
			
			
		}
		
		if(takingPreReq == true) {
			newList.add(course);
		}
		
		
		
		
		
	}
	
	return newList;
		
	
		
		
		
	}
	
	public void printAllCourses() {
		for(Course a : courses) {
			System.out.println(a.toString());
		}
	}
	
	int getTotalCourses() {
		return courses.size();
	}

	
}
