import java.util.Scanner;
public class Variaciones{
	public static void main (String args[]){
	Scanner sc=new Scanner(System.in);
	double NotasNum;
	System.out.println("¡Bienvendi@ al Sistema de Calificaciones de la Universidad ZAX!");
	System.out.println("Por favor, capture la nota numerica en un rango del 0.0 al 5.0.");
	NotasNum= sc.nextDouble();
	
	if (NotasNum >= 0.0) && (NotasNum <= 1.0)
		System.out.println("Tiene una nota P (Pesimo) ");
	else
	   if (NotasNum >= 1.1) && (NotasNum <= 2.0)
		System.out.println("Tiene una nota M (Mal) ");
	else 
	   if (NotasNum >= 2.1) && (NotasNum <= 2.9)
		System.out.println("Tiene una nota R (Regular) ");
	else
	   if (NotasNum >= 3.0) && (NotasNum <= 4.0) 
		System.out.println("Tiene una nota B (Bien) ");
	else
	   if (NotasNum >= 4.1) && (NotasNum <= 5.0)
		System.out.println("Tiene una nota E (Excelente)");
	}
}