package parallelStream;

import java.util.Arrays;
import java.util.List;

public class ParallelDemo {
	public static void main(String[] args) {
		List<String> noms = Arrays.asList("Ali", "Sami", "Omar", "Amine");

		noms.parallelStream().map(String::toUpperCase).forEach(System.out::println); // ?? ordre non garanti
	}
}
