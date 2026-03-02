package Student;

import java.util.ArrayList;

public class GenericList<t> {
	ArrayList<t> items;
	
	
	GenericList(){
		items =new  ArrayList<>();
	}
	
	
	
	void add(t item) {
	items.add(item);
	}
	


	    public t get(int index) {
	        
	    	if(!(index <0)) 
	    		return items.get(index);
	    
	    	
	    	return null;
	    }

	    public boolean remove(t item) {
	        return items.remove(item);
	    }

	    public int size() {
	        return items.size();
	    }

	    public boolean isEmpty() {
	        return items.isEmpty();
	    }

	    public void clear() {
	        items.clear();
	    }
	    boolean contains(t item) {
	    	return items.contains(item);
	    }
	    ArrayList<t> getAll(){
	    	ArrayList<t> newList = new ArrayList<>();
	    	
	    	for(t a: items) {
	    		newList.add(a);
	    	}
	    	
	    	return  newList;
	    	
	    	
	    }
	    void addAll(ArrayList<t> other) {
	    for(t a :other)	{
	    	items.add(a);
	    }
	    }
	    <U extends t> void addAllFrom(GenericList<U> other) {
	    	for(int i =0;i<other.size();i++) {
	    		U element = other.get(i);
	    		items.add(element);
	    	}
	    }
	
	
}
