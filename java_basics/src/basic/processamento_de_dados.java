package basic;

public class processamento_de_dados {

	public static void main(String[] args) {
		int x;
		
		double y;
		
		x = 5;
		y = 2 * x;
		
		System.out.println(x);
		System.out.println(y);
		
		double b = 6.0;
		double h = 5.0;
		double B = 8.0;
		
		double area;
		
		area = (b + B) / 2.0 * h;
		
		System.out.println(area);
		
		int a, c;
		
		double resultado;
		
		a = 5;
		c = 2;
		
		resultado = (double) a / c;  // como "a" e "c" sao inteiros, ele retorna um numero inteiro, mesmo em uma divisao. 
										//Ai precisa colocar (double) na frente para deixar implícito 
		
		System.out.println(resultado);
		
		double t;
		int r;
		
		t = 5.0;
		r = (int)t;
		
		System.out.println(r);
		
	}

}
