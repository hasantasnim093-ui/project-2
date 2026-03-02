package Student;

public class Enrollment {
	 private String enrollmentId;
	    private String studentId;
	    private String courseCode;
	    private String grade;     // "A", "B", "C", "D", "F", or null
	    private String semester;     private int creditHours; 

	    // Constructor
	    public Enrollment(String enrollmentId, String studentId,
	                      String courseCode, String grade, String semester,int creditHours) {
	        this.enrollmentId = enrollmentId;
	        this.studentId = studentId; this.creditHours = creditHours;
	        this.courseCode = courseCode;
	        this.grade = grade;
	        this.semester = semester;
	    }
	    Enrollment(String studentId, String courseCode, String semester, String grade){
	    	this.studentId = studentId; this.courseCode = courseCode; this.semester = semester; this.grade = grade;
	    }

	    // Getters
	    public String getEnrollmentId() {
	        return this.enrollmentId;
	    }
	    public int getCreditHours() {
	    	return this.creditHours;
	    }

	    public String getStudentId() {
	        return this.studentId;
	    }

	    public String getCourseCode() {
	        return this.courseCode;
	    }

	    public String getGrade() {
	        return this.grade;
	    }

	    public String getSemester() {
	        return this.semester;
	    }

	    // Setters
	    public void setEnrollmentId(String enrollmentId) {
	        this.enrollmentId = enrollmentId;
	    }

	    public void setStudentId(String studentId) {
	        this.studentId = studentId;
	    }

	    public void setCourseCode(String courseCode) {
	        this.courseCode = courseCode;
	    }
	    public void setSemister(String Semister) {
	    	this.semester = Semister;
	    }
	    public void setCreditHours(int creditHours) {
	    	this.creditHours=creditHours;
	    }
	    
	    
	    public void setGrade(String grade) {
	    	switch(grade) {
	    	case "A": case "a":case "B": case "b":
	    	case "C": case "c":	case "D": case "d":case "F": case "f":
	    		
	    		this.grade = grade;
	    		break;
	    		
	    		default:
	    			System.out.println("Invalid Grade entered ");
	    	}
	    }
	    public String toString() {
	        return "Enrollment ID: " +this.enrollmentId + " " +
	               "Student ID: " + this.studentId +  " " +
	               "Course Code: " + this.courseCode +  " " +
	               "Grade: " + this.grade +  " " +
	               "Semester: " + this.semester;
	    }
	  public double getGradePoints() {
		  if(this.grade == null) {
			  return 0.0;
		  }
		  
		  
		  switch(this.grade) {
	    	case "A": case "a": return 4.0; case "B": case "b": return 3.0;
	    	case "C": case "c": return 2.0;	case "D": case "d": return 1.0;case "F": case "f":return 0.0;
	    		
	    		
	    		
	    		default:
	    			return -1.0;
	    	}
	    }
	  
	  boolean isPassing() {
		  switch(this.grade) {
	    	case "A": case "a": return true; case "B": case "b": return true;
	    	case "C": case "c": return true;	case "D": case "d": return true;case "F": case "f":return false;
	    		
	    		
	    		
	    		default:
	    			return false;
	    	}
	    }
	  }


