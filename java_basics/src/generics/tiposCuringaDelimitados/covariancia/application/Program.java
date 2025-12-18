package generics.tiposCuringaDelimitados.covariancia.application;

import java.util.ArrayList;
import java.util.List;

public class Program {

	public static void main(String[] args) {

		List<Integer> intList = new ArrayList<>();
		intList.add(10);
		intList.add(5);

		List<? extends Number> list = intList;

		Number x = list.get(0);

		System.out.println(x);

		// list.add(20); erro -> nao pode inserir pq o compilador nao sabe o tipo
	}

}
