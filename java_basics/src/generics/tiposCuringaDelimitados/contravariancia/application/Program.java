package generics.tiposCuringaDelimitados.contravariancia.application;

import java.util.ArrayList;
import java.util.List;

public class Program {

	public static void main(String[] args) {

		List<Object> myObjs = new ArrayList<>();
		myObjs.add("Maria");
		myObjs.add("Alex");

		List<? super Number> myNums = myObjs; // pode ser um number ou qualquer super de number (como object)

		myNums.add(10);
		myNums.add(3.14);

		// Number x = myNums.get(0); erro -> Nao pode acessar os objetos da lista
	}

}
