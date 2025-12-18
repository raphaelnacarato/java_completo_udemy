package set.explanation1.application;

import java.util.LinkedHashSet;
import java.util.Set;

public class Program {

	public static void main(String[] args) {

		// Set<String> set = new HashSet<>(); // mais rapido, mas nao mantem ordem
		// Set<String> set = new TreeSet<>(); // mais lento, mas ordena os elementos
		Set<String> set = new LinkedHashSet<>(); // intermediário, e mantem a ordem de inserção

		set.add("Tv");
		set.add("Tablet");
		set.add("Notebook");

		// set.remove("Tablet");
		// set.removeIf(x -> x.length() >= 3);
		set.removeIf(x -> x.charAt(0) == 'T');

		for (String p : set) {
			System.out.println(p);
		}
	}

}
