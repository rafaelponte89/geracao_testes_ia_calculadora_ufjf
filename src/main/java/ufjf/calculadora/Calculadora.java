package ufjf.calculadora;
import java.util.Scanner;

public class Calculadora {
	private float n1 = 0;
	private float n2 = 0;
	
	
	public float somar(float n1, float n2) {
		
		return n1 + n2;
		
	}
	
	public float subtrair(float n1, float n2) {
		return n1 - n2;
	}
	
	public float dividir(float n1, float n2) {
		try {
			return n1 / n2;
		} catch(Exception e) {
			System.out.println("Erro, Divisão por 0!!!");
			return 0;
			
		}
	}
	
	public float multiplicar(float n1, float n2) {
		
		return n1 * n2;
	}
	
	

	public static void main(String[] args) {
		System.out.println("Sistema Calculadora");

		
		Scanner entrada = new Scanner(System.in);
		Calculadora calculadora = new Calculadora();
		
		System.out.println("Entre com o primeiro número: ");
		float n1 = entrada.nextFloat();
		System.out.println("Entre com o segundo número: ");
		float n2 = entrada.nextFloat();
		System.out.println("Entre com a operação: ");

		String op = entrada.next();
		System.out.println(op);
		float resultado = 0;
		
		if (op.equals("+")) {
			resultado = calculadora.somar(n1,n2);
		}else if ( op.equals("-")) {
			resultado = calculadora.subtrair(n1, n2);
		}else if ( op.equals("*")) {
			resultado = calculadora.multiplicar(n1, n2);
		}else {
			resultado = calculadora.dividir(n1, n2);
		}
		
		System.out.println(n1 + " " + op + " " + n2 + " = " + resultado);
		

	}

}
