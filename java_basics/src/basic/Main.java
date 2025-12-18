package basic;

import java.util.Locale;

public class Main {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US); // setar região ao seu codigo
		// System.out.print("Bom dia!"); // imprimi no console sem quebrar linha

		int y = 32; // variavel com numero inteiro
		System.out.println(y);

		double x = 10.345676; // variavel com numero quebrado
		System.out.println(x);
		System.out.printf("%.2f%n", x); // imprimi formatado (printf), e o codigo entre aspas significa 2 casas decimais
		System.out.printf("%.4f%n", x);

		System.out.println("RESULTADO = " + x); // concatenar texto

		System.out.printf("RESULTADO = %.2f metros%n", x); // concatenar com formatacao de numero -> o %n no final é
															// para quebra de linha

		String nome = "Maria";
		int idade = 32;
		double renda = 4000.0;

		System.out.printf("%s tem %d anos e ganha R$ %.2f reais%n", nome, idade, renda);

		// %f = ponto flutuante (double)
		// %d = inteiro (int)
		// %s = texto (String)
		// %n = quebra de linha
	}

}
