package Student;

public class Student {

private String StudentId;private String firstName;
private	String lastName;private String email;
private	double gpa;private String major;private int year;
	
	Student(String StudentId ,String firstName,String lastName,String email,String major,double gpa,int year){
		this.StudentId= StudentId; this.firstName= firstName; this.lastName= lastName;
		this.email = email; this.major = major; this.gpa = gpa; this.year = year;
	}
	Student(){
		this.StudentId ="00000";
	}
	
	public String getStudentId() {
        return this.StudentId;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public String getLastName() {
        return this.lastName;
    }

    public String getEmail() {
        return this.email;
    }

    public double getGpa() {
        return this.gpa;
    }

    public String getMajor() {
        return this.major;
    }

    public int getYear() {
        return this.year;
    }

    // Setters
    public void setStudentId(String studentId) {
        this.StudentId = studentId;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    public void setMajor(String major) {
    	this.major=major;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    public void setGpa(double gpa) {
    	
    	if(gpa < 0.0 || gpa > 4.0) {
    		System.out.println("invalid gpa number entered ");
    	}else {
    		this.gpa= gpa;
    	}
    	
    
    }
    
    public void setYear(int year) {
    	if(year <0 ) {
    		System.out.println("invalid year entered ");
    	}else {
    		this.year = year;
    	}
    }
    public String toString() {
        return "Student ID: " + this.StudentId +
               ", Name: " + this.firstName + " " + this.lastName +
               ", Email: " + this.email +
               ", GPA: " + this.gpa +
               ", Major: " + this.major +
               ", Year: " + this.year;
    }
    
    public boolean equals(Object obj) {
    	if(this == obj) {
    		return true;
    	}
    	
    	
    	if(this == null) {
    		return false;
    	}
    	
    	if(obj instanceof Student) {
    		Student a = (Student)obj;
    		
    		return a.getStudentId().equals(this.getStudentId());
    			
    	}
    	return false;
    	
    	
    	
    	
    	
    }
    
    public int hashcode() {
    	return this.StudentId.hashCode();
    }
  public  String getFullName() {
    	return this.firstName + " " + this.lastName;
    }
  
  void compareTo(Student other){
	 if(this.gpa > other.gpa){
		 
	 }
  }
  
  
  

    
    
	
	
	
	
	
	
	
	
}
