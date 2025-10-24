import java.util.Scanner;
public class Primos{
	public static void main (String args[]){
	Scanner sc=new Scanner(System.in);
	int Num;
	boolean Primo= true;
	System.out.println("Ingrese el numero");
	Num= sc.nextInt();
	
	if (Num <=1)
		Primo=false;
	else{
	   if (Num % 2==0)
		Primo= false;
	}

	if (Primo)
		System.out.println("El numero " + Num + " es primo");
	else
		System.out.println("El numero " + Num + " no es primo");
	
    }
}