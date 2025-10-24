import java.util.Scanner;
public class Descuentazos{
	public static void main (String args[]){
	Scanner sc=new Scanner(System.in);
	int NumeroElegido;
	double Descuento, Total1, Total2;
	System.out.println("Ingrese el total de la compra realizada");
	Total1= sc.nextDouble();
	System.out.println("Ahora elija un numero del 1 al 100");
	NumeroElegido= sc.nextInt();

	if (NumeroElegido < 74)
		Descuento=(Total1*0.15);
	else
		Descuento=(Total1*0.20);

	System.out.println("Haz elegido el numero: " + NumeroElegido + " por lo que se te aplicara un descuento de: " + Descuento + " pesos.");
	Total2=(Total1-Descuento);
	System.out.println("Por lo que tu total a pagar ahora es de: " +Total2);
	}
}