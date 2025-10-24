import java.util.Scanner;
public class Numeros{
	public static void main (String args[]){
	Scanner sc=new Scanner(System.in);
	int Num1, Num2, Num3, Suma;
	double Prom;
	System.out.println("Este sistema esta programado para determinar si cual numero es mayor, menor y/o son iguales.");
	System.out.println("Ingrese el primer valor");
	Num1=sc.nextInt();
	System.out.println("Ingrese el segundo valor");
	Num2=sc.nextInt();
	System.out.println("Por ultimo, ingrese el tercer valor");
	Num3=sc.nextInt();
	
	if((Num1>Num2)&&(Num1>Num3))
		System.out.println("De los 3 numeros, el mayor es el numero: " +Num1);
	else{
	   if((Num2>Num1)&&(Num2>Num3))
		 System.out.println("De los 3 numeros, el mayor es el numero: " +Num2);
	else
		System.out.println("De los 3 numeros, el mayor es el numero: " +Num3);


	if((Num1<Num2)&&(Num1<Num3))
		System.out.println("El numero " + Num1 + " es el menor de los 3.");
	else{
	   if((Num2<Num1)&&(Num2<Num3))
		System.out.println("El numero " + Num2 + " es el menor de los 3.");
	
	else
		System.out.println("El numero " + Num3 + " es el menor de los 3.");
	

	if((Num1==Num2)&&(Num2==Num3))
		System.out.println("Los 3 numeros son iguales");
	  }
	}

	Suma=(Num1+Num2+Num3);
	Prom=(Suma/3);
	System.out.println("El promedio que se obtiene es de:" +Prom);
	}
}
	