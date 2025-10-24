import java.util.Scanner;
public class TotalPulsaciones{
	public static void main (String args[]){
	Scanner sc=new Scanner(System.in);
	int Edad;
	double Pulsaciones=0;
	System.out.println("¿Cual es su edad?");
	Edad= sc.nextInt();
	Pulsaciones=(220-Edad)/10;
	System.out.println("Usted tiene un total de " +Pulsaciones+ " pulsaciones por cada 10 segundos de ejercicio.");
	}
}
	