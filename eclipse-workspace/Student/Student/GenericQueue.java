package Student;

import java.util.ArrayList;

public class GenericQueue<T> {

	ArrayList<T> items;
	void enqueue(T item) {
		items.add(item);
	}
	
	T dequeue() {
		T saved = null;
		for(T a: items) {
			items.remove(a); saved = a; break;
		}
		return saved;
	}
	T peek() {
		return items.get(0);
	}
	boolean isEmpty() {
		return items.isEmpty();
	}
	int size() {
		return items.size();
	}
	
	
	
	
	
	
}
