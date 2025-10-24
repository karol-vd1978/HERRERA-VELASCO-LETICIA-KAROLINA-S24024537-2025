import java.util.Scanner;
public class PromedioGeneral{
	public static void main (String args[]){
	Scanner sc=new Scanner(System.in);
	String Nombre;
	int Materia1, Materia2, Materia3, Suma=0;
	double PromGeneral;
	System.out.println("Escriba su nombre:");
	Nombre= sc.nextLine();
	System.out.println("Ingrese la calificacion de su primer materia");
	Materia1= sc.nextInt();
	System.out.println("Ingrese la calificacion de su segunda materia");
	Materia2= sc.nextInt();
	System.out.println("Ingrese la calificacion de su tercera materia");
	Materia3= sc.nextInt();
	Suma=(Materia1+Materia2+Materia3);
	PromGeneral=(Suma/3);
	System.out.println(" El promedio que obtuvo " + Nombre + " fue de:" +PromGeneral);
	}
}
