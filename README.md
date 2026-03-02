# project-2

Student class - this class takes in relevent info for its current school , such as IDs , credits, name, etc.
Course class - takes in info in its constructor such as course code, and type of classes 
StudentMananger class - A wrapper of Arraylist , helps add, remove, find students. convenient for dealing with large student data 
Enrollment.java class - contains the enrollment Id and helps process each individual enrollment of class or course
EnrollmentManager.java - helps manange all enrollment , through also adding or removing 
CourseManager.java - helps process all the courses such find the course, Instrcutor of course.
ArrayListUtils.java  - A demonstration of the Arraylist class which takes in any type through its use of generics contains add, remove, etc..
GenericList.java -  a demonstration of geneirc class to help understand the whys behind generics 
GenericStack.java - a Wrapper of arrayList its made to stimulate the data structure Stack which is FIRST in Last out first , contains pop , push methods
GenericQueue.java  - A wrapper of ArrayList, a demonstration of Queue stata structure , often considered the First in First out 
Pair.java - A double generic type class "<t,v>" which can take in two any types, it can be usefull when handling multiple classes such as student and course classes
ReportGenerator.java - this class generates the students and course reports through accessing there individual classes 
StudentManagementSystemMain.java - this is a test main class that provides what this project is about and indicatws the process in how it work
ArrayListOperationsDemo.java - this classes demonstrates the ArrayList class and how it operates through its various methods such as add, remove etc.
ArrayListVsArrayDemo.java - A comaprison class to generate report and indicate data structure is better Arraylist or Arrays?

How to compile this system?
Use this system when processing multiple student or course info and regarding the enrollments they contain 
*Create student or course or enrollment objects and process them throigh there management classes

Design decison i have made - 
In terms of when to use ArrayList ands when to use Arrays. i have noticed ArrayList has its great perks and its flexibility when dealing with multiple data structures through its implementations of Generics

Challanges i have encountered?
When implementing the the .equals method in the pair class 
i have learned that first you jsut check if our current class (this) is the same as the object (obj) if it is then return true
next check if its obj is a null --> null? return false;
next check if the obj variable part of our given class --> we check this through obj instanceof (our current class) then we can return true but we want to check if its not --> then return false
lastly re shape our object (obj) into a our current class which is pair --> pair<?,?> (?,?) means any type so it is flexible to initialize our obj 
--> pair<?,?> p (pair<?,?>) obj
now we can check if first value == obj first value , same with second value
we can just do a returen statememnt which should return a boolean
return this.first.equals(p.first) && this.second.equals(p.second);

since this contained a generic type i was confused in how to approach this which i then consulted AI and read online documentation in geeksforgeeks

WHAT I learned about arrayList and Arrays
when adding in arrays most process it takes manually 
rather in ArrayList where when added theres internal process that helps resize 

same with removal

in ArrayList it is more flexible as generics is implemented when handling types rather in arrays where to use it you must use one type when declaring







