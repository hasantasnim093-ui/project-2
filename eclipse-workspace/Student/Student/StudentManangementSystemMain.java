package Student;

import java.util.ArrayList;

public class StudentManangementSystemMain {

	public static void main(String[] args) {
		Student s1 = new Student(
			    "S1001",
			    "Alice",
			    "Johnson",
			    "alice.johnson@university.edu",
			    "Computer Science",
			    3.85,
			    2
			);

			Student s2 = new Student(
			    "S1002",
			    "Michael",
			    "Smith",
			    "michael.smith@university.edu",
			    "Mechanical Engineering",
			    3.42,
			    3
			);

			Student s3 = new Student(
			    "S1003",
			    "Sofia",
			    "Martinez",
			    "sofia.martinez@university.edu",
			    "Biology",
			    3.91,
			    1
			);
			Student s4 = new Student(
				    "S1004",
				    "David",
				    "Lee",
				    "david.lee@university.edu",
				    "Mathematics",
				    3.67,
				    4
				);

				Student s5 = new Student(
				    "S1005",
				    "Emma",
				    "Williams",
				    "emma.williams@university.edu",
				    "Business Administration",
				    3.25,
				    2
				);
		
		StudentManager sm = new StudentManager();
		sm.addStudent(s3);sm.addStudent(s4);sm.addStudent(s1);sm.addStudent(s2);sm.addStudent(s5);
	System.out.println(	sm.removeStudent( "S1003"));
		System.out.println();System.out.println();
		System.out.println("=====================   Student   ==========================");
		
		
		System.out.println();System.out.println();
		
		ArrayList<String> prereq1 = new ArrayList<>();
		prereq1.add("CS101");  // Example prerequisite

		ArrayList<String> prereq2 = new ArrayList<>();
		prereq2.add("MATH101");
		prereq2.add("PHYS101");

		ArrayList<String> prereq3 = new ArrayList<>(); // No prerequisites
		
		Course c1 = new Course(
			    "CS201",
			    "Data Structures",
			    4,
			    "Dr. Alice Johnson",
			    50,
			    prereq1
			);

			Course c2 = new Course(
			    "MATH201",
			    "Linear Algebra",
			    3,
			    "Dr. Michael Smith",
			    40,
			    prereq2
			);

			Course c3 = new Course(
			    "ENG101",
			    "English Literature",
			    3,
			    "Prof. Sofia Martinez",
			    60,
			    prereq3
			);

			Course c4 = new Course(
			    "BIO301",
			    "Genetics",
			    4,
			    "Dr. David Lee",
			    30,
			    prereq1
			);

			Course c5 = new Course(
			    "BUS201",
			    "Marketing Principles",
			    3,
			    "Prof. Emma Williams",
			    45,
			    prereq3
			);
			
			
			CourseManager cm = new CourseManager();
			
			cm.addCourse(c5);  cm.addCourse(c4);   cm.addCourse(c3);  cm.addCourse(c2);  cm.addCourse(c1);
		System.out.println(   cm.findCourse(  "CS201")); System.out.println(cm.findCourse("cs601"));
		
		
			System.out.println();System.out.println();
			System.out.println("=====================   Course   ==========================");
			
			
			System.out.println();System.out.println();
			
			Enrollment e1 = new Enrollment(
				    "E1001",
				    "S1001",      // studentId
				    "CS201",      // courseCode
				    "A",          // grade
				    "Fall 2025",  // semester
				    4             // creditHours
				);

				Enrollment e2 = new Enrollment(
				    "E1002",
				    "S1002",
				    "MATH201",
				    "B+",
				    "Fall 2025",
				    3
				);

				Enrollment e3 = new Enrollment(
				    "E1003",
				    "S1003",
				    "ENG101",
				    "A-",
				    "Spring 2026",
				    3
				);

				Enrollment e4 = new Enrollment(
				    "E1004",
				    "S1004",
				    "BIO301",
				    "B",
				    "Spring 2026",
				    4
				);

				Enrollment e5 = new Enrollment(
				    "E1005",
				    "S1005",
				    "BUS201",
				    "A",
				    "Fall 2025",
				    3
				);

				
				
				
				EnrollmentManager em = new EnrollmentManager();
				em.enrollStudent(  "S1001", "CS201", "Fall 2025",  "A");em.enrollStudent(  "S1001", "CS201", "Fall 2025",  "A");
				em.enrollStudent(  "S1002", "MATH201", "Fall 2025","B+");
				em.enrollStudent(  "S1004", "ENG101",   "Spring 2026",    "B");
			 System.out.println(  em.getEnrollmentCount("CS201"));
				System.out.println(	 em.calculateStudentGpa("S1001"));
				
				
				GenericList<Enrollment> gL = new GenericList<>();
				gL.add(e1);gL.add(e2);gL.add(e3);
				System.out.println(gL.remove(e5));
	//using generic it helps manage data types through it being able t be created for any data type
				
				System.out.println();System.out.println();
				System.out.println("=====================   Enrollment   ==========================");
				
				
				System.out.println();System.out.println();
				
				
	}

}
