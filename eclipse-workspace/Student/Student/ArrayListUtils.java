package Student;

import java.util.ArrayList;
import java.util.function.Predicate;

public class ArrayListUtils {

	
	
	
	
	
	public static <T> void swap(ArrayList<T> list, int index1, int index2) {
	
		T temp = list.get(index1);
		list.set(index1, list.get(index2));
		list.set(index2, temp);
		
		
		
		
		
	}
	
	public static <T extends Comparable<T>> T findMax(ArrayList<T> list) {
		T max = list.get(0);
		
		
		for(int i =0;i<list.size()-1;i++) {
			
			if(list.get(i).compareTo(list.get(i+1)) >0 ) {
				max = list.get(i+1);
			}
			
			
			
			
			
			
			
		}
		return max;
		
		
	}
	
	public static <T> ArrayList<T> filter(ArrayList<T> list, Predicate<T> condition){
		
		ArrayList<T> newList = new ArrayList<>();
		
		for(int i=0;i<list.size();i++) {
			
			T element = list.get(i);
			
			if(condition.test(element)) {
			    
				newList.add(element);
				
			}
			
			
			
			
		}
		
		return newList;
		
}
	
	
	public static <T> void reverse(ArrayList<T> list) {

		int low = 0;
		int high = list.size();
		
		
		while(low<high) {
			
			
T temp = list.get(low);

list.set(high, list.get(low));
list.set(high, temp);



		}
		
		
		
		
		
		
		
		
	}
	public static <T> ArrayList<T> merge(ArrayList<T> list1, ArrayList<T> list2){
		ArrayList<T> newList = new ArrayList<>();
		
		for(T a : list1) {
			newList.add(a);
		}
		for(T a : list2) {
			newList.add(a);
		}
		
		return newList;
		
		
		
		
	}
	public static <T extends Number> double sum(ArrayList<T> numbers) {
		double total = 0.0;
		for(int i=0;i<numbers.size();i++) {
			total+= numbers.get(i).doubleValue();
		}
		
		return total;
	}
	public static <T extends Number> double average(ArrayList<T> numbers) {
		double total = 0.0;
		for(int i=0;i<numbers.size();i++) {
			total+= numbers.get(i).doubleValue();
		}
		
		return total/numbers.size();
	}
	public static <t extends Number & Comparable<t>> ArrayList<t> filterAbove(ArrayList<t> numbers, t threshold){
		ArrayList<t> newList = new ArrayList<>();
		
		for(t a : numbers) {
			if(a.doubleValue() > threshold.doubleValue()) {
				newList.add(a);
			}
		}
		
		return newList;
	}
	public static double sumNumbers(ArrayList<? extends Number> numbers) {
		double sum=0.0;
		for(Number n: numbers ) {
			sum+=n.doubleValue();
		}
		
		return sum;
	}
	public static void addNumbers(ArrayList<? super Integer> list) {
	list.add(10); list.add(3);	
	
}
	public static void printList(ArrayList<?> list) {
		for(Object a : list) {
		     System.out.println(a);
		}
	}
	
	
	
	
	
	
	
	
	
}
