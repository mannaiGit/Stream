package stream;

import java.util.Arrays;
import java.util.List;

public class StreamDemo {
	public static void main(String[] args) {
		List<String> noms = Arrays.asList("Ali", "Sami", "Omar", "Amine");

		noms.stream().filter(n -> n.startsWith("A")) // étape intermédiaire
				.map(String::toUpperCase) // étape intermédiaire
				.sorted() // étape intermédiaire
				.forEach(System.out::println); // étape terminale
	}
}
