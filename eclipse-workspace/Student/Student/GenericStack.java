package Student;

import java.util.ArrayList;

public class GenericStack<T> {

	ArrayList<T> items;
	
	GenericStack(){
		items= new ArrayList<>();
	}
	
	void push(T item) {
		items.add(item);
	}
	
	T pop() {
	
		
		return items.remove(items.size()-1);
		
	}
	
	T peek () {
	
		
		
		return items.get(items.size()-1);
	}
	
	boolean isEmpty() {
		return items.isEmpty();
	}
	int size() {
		return items.size();
	}
	void clear() {
		items.clear();
	}
	
	
	
	
	
	
	
	
}
