package il.ac.tau.cs.software1.collections;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Collections;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		// TODO: implement
		Map<Character, Map<String,Integer>> counts = new HashMap<>();
		for (Map<Character, Set<String>> dict: mapsList){
			for(Character c: dict.keySet()){
				counts.putIfAbsent(c, new HashMap<>());
				Map<String, Integer> strCounts = counts.get(c);
				for (String s : dict.get(c)){
					strCounts.put(s, strCounts.getOrDefault(s,0)+1);
				}
			}
		}
		Map<Character, Integer> res = new HashMap<>();
		for (Character c: counts.keySet()){
			int maxCount=0;
			for (int count: counts.get(c).values()){
				if (count>maxCount){
					maxCount=count;
				}
			}
			res.put(c,maxCount);
		}
		return res;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		// TODO: implement
		List<Integer> sorted = new ArrayList<>(lst);
		Comparator<Integer> comparator= new Comparator<>(){
			@Override
			public int compare(Integer a, Integer b){
				int remA=a%p;
				int remB=b%p;
				if (remA==remB){return 0;}
				return Double.compare(Math.cos(remA),Math.cos(remB));
			}
		};
		Collections.sort(sorted, comparator);
		return sorted;
	}
}
