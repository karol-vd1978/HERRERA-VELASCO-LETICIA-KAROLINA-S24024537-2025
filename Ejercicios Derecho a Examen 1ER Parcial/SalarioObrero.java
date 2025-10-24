import java.util.Scanner;
public class SalarioObrero{
	public static void main (String args[]){
	Scanner sc=new Scanner(System.in);
	double SalarioA, SalarioN, Aumento;
	System.out.println("¿Cual es su salario actual?");
	SalarioA= sc.nextDouble();
	
	Aumento=(SalarioA*0.25);
	System.out.println("Su salario obtuvo un aumento de: "+Aumento+ " pesos");
	SalarioN=(SalarioA+Aumento);
	System.out.println("Su salario nuevo es de: " +SalarioN+ " pesos");
	}
}