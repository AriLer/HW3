package il.ac.tau.cs.software1.collections;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * 
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Map<String, Integer>> countMap = new HashMap<>();

		for (Map<Character, Set<String>> map : mapsList) {
			for (Character key : map.keySet()) {
				if (!countMap.containsKey(key)) {
					countMap.put(key, new HashMap<>());
				}
				Map<String, Integer> inner = countMap.get(key);
				for (String s : map.get(key)) {
					inner.put(s, inner.getOrDefault(s, 0) + 1);
				}
			}
		}
		Map<Character, Integer> result = new HashMap<>();
		for (Character key : countMap.keySet()) {
			int max = 0;
			for (int count : countMap.get(key).values()) {
				max = Math.max(max, count);
			}
			result.put(key, max);
		}
		return result;
	}

	/*
	 * @pre: p is a prime number
	 * 
	 * @pre: the numbers in lst are not negative
	 * 
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> sorted = new ArrayList<>(lst);
		Collections.sort(sorted, new Comparator<Integer>() {
			@Override
			public int compare(Integer a, Integer b) {
				return Double.compare(Math.cos(a % p), Math.cos(b % p));
			}
		});
		return sorted;
	}
}
