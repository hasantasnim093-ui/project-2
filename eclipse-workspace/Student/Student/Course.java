package Student;

import java.util.ArrayList;

public class Course {

    private String courseCode;
    private String courseName;
    private int credits;
    private String instructor;
    private int maxEnrollment;
    private ArrayList<String> prerequisites;

    // Constructor with all parameters
    public Course(String courseCode, String courseName, int credits,
                  String instructor, int maxEnrollment,
                  ArrayList<String> prerequisites) {

        this.courseCode = courseCode;
        this.courseName = courseName;
        this.credits = credits;
        this.instructor = instructor;
        this.maxEnrollment = maxEnrollment;
        this.prerequisites = prerequisites;
    }
    public Course() {
    	
    }

    

    

    public String getCourseCode() {
        return this.courseCode;
    }

    public String getCourseName() {
        return this.courseName;
    }

    public int getCredits() {
        return this.credits;
    }

    public String getInstructor() {
        return this.instructor;
    }

    public int getMaxEnrollment() {
        return this.maxEnrollment;
    }

  

    



    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }

    public void setMaxEnrollment(int maxEnrollment) {
        this.maxEnrollment = maxEnrollment;
    }
    
    public String toString() {
        return "Course Code: " + courseCode +
               " ,Course Name: " + courseName +
               " ,Credits: " + credits +
               " ,Instructor: " + instructor +
               " ,Max Enrollment: " + maxEnrollment +
               " ,Prerequisites: " + prerequisites;
    }
  public void addPrerequisite(String courseCode) {
    	 prerequisites.add(courseCode);
    }
  boolean hasPrerequisite(String courseCode) {
	   for(String a : prerequisites) {
		   if(a.equalsIgnoreCase(courseCode)) {
			   return true;
		   }
	   }
	   return false;
  }
 public  ArrayList<String> getPrerequisites(){
	  ArrayList<String> newList =prerequisites;
	  
	  return newList;
  }
    
    
    
    
    
    }
