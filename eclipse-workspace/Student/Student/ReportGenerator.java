package Student;

import java.util.ArrayList;

public class ReportGenerator {

	
void generateStudentReport(String studentId, StudentManager sm, EnrollmentManager em){
		
	Student element=sm.findStudent(studentId);
	ArrayList<Enrollment> courses = em.getEnrollmentsByStudent(studentId);


	if(element == null) {
		System.out.println("ID unavailable");
		return;
	}
	
	System.out.println("Student Info: "+ element.toString());
	
	System.out.println("Student GPA: "+ element.getGpa());
	
	System.out.println("current courses: ");
	
	for(Enrollment em1 : courses) {
		System.out.println(em1);
	}
	
	
	
	
	
	}

void generateCourseReport(String courseCode, CourseManager cm, EnrollmentManager em) {
	
	ArrayList<String> studentInCourse = em.getStudentsInCourse(courseCode);
	Course course = cm.findCourse(courseCode);
	
	
	System.out.println("Course: "+  course);
	System.out.println();
	
	
	System.out.println("Student in  the course: ");
	
	for(String s : studentInCourse) {
		System.out.println(s);
	}
	
	
	
	
	
	
	
	
	
}

void generateMajorReport(String major, StudentManager sm) {
	ArrayList<Student> st = sm.getStudentsByMajor(major);
	
	
	
	System.out.println("All student doing " + major +" : " );
	for(Student a : st) {
		System.out.println(a);
	}

}
void generateHonorRollReport(StudentManager sm, double minGpa) {
	ArrayList<Student> aL = sm.getHonorStudents(minGpa);
	
	
	
	System.out.println("honor students: ");
	
	for(Student a: aL) {
		System.out.println(a);
	}
	
	
}
	
	
	
	
	
	
	
	
	
	
	
}
