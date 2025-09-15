package reduce;

import java.util.Arrays;
import java.util.List;

public class ReduceDemo {
	public static void main(String[] args) {
		List<Integer> nombres = Arrays.asList(1, 2, 3, 4, 5);

		int somme = nombres.stream().reduce(0, (a, b) -> a + b);

		int produit = nombres.stream().reduce(1, (a, b) -> a * b);

		System.out.println("Somme = " + somme); // 15
		System.out.println("Produit = " + produit); // 120
	}
}
