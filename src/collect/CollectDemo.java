package collect;

import java.util.*;
import java.util.stream.Collectors;

public class CollectDemo {
	public static void main(String[] args) {
		List<String> noms = Arrays.asList("Ali", "Sami", "Omar", "Amine", "Ali");

		// Collecter en List
		List<String> liste = noms.stream().filter(n -> n.length() > 3).collect(Collectors.toList());

		// Collecter en Set (supprime doublons)
		Set<String> ensemble = noms.stream().collect(Collectors.toSet());

		// Collecter en Map
		Map<String, Integer> map = noms.stream().collect(Collectors.toMap(n -> n, String::length, (a, b) -> a));

		System.out.println(liste); // [Sami, Omar, Amine]
		System.out.println(ensemble); // [Ali, Sami, Omar, Amine]
		System.out.println(map); // {Ali=3, Sami=4, Omar=4, Amine=5}
	}
}
