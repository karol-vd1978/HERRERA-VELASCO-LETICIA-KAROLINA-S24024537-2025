import java.util.Scanner;
public class Pares{
	public static void main (String args[]){
	Scanner sc=new Scanner(System.in);
	int Num;
	System.out.println("Ingrese el numero");
	Num= sc.nextInt();
	
	if (Num % 2==0)
		System.out.println("El numero " + Num + " es par.");
	else
		System.out.println("El numero " + Num + " es non o impar.");
	}
}
	
	