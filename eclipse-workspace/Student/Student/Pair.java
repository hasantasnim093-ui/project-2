package Student;


import java.util.*;

public class Pair<K, V> {
	 private K first;
	    private V second;

	    // Constructor
	    public Pair(K first, V second) {
	        this.first = first;
	        this.second = second;
	    }

	    // Getter for first
	    public K getFirst() {
	        return this.first;
	    }

	    // Setter for first
	    public void setFirst(K first) {
	        this.first = first;
	    }

	    // Getter for second
	    public V getSecond() {
	        return this.second;
	    }

	    // Setter for second
	    public void setSecond(V second) {
	        this.second = second;
	    }
	    
	    
	    
	    public  String toString(){
	    return "first" + this.first + " .Second"+ this.second;
	    }
	    public boolean equals(Object obj) {
		    if(this == obj) {
		    	return true;
		    }
		    
		    if(obj == null ) {
		    	return false;
		    }
		    if(!(obj instanceof Pair )) 
		    	return false;
		   
		    
		    
		    Pair<? , ? > newVar = (Pair<?,?>)obj;
		    
		    
		    return this.first.equals(newVar.first) && this.second.equals(newVar.second);
	    
		    
	}
		    
		  public int  hashCode(){
		    	return java.util.Objects.hash(this.first,this.second);
		    }
		 
		    
	    
	    
	    
	    
	    
	    
	    
	}

