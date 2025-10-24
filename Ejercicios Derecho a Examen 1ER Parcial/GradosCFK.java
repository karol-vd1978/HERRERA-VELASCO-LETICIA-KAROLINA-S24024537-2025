import java.util.Scanner;
public class GradosCFK{
	public static void main (String args[]){
	Scanner sc=new Scanner(System.in);
	double GradosC, GradosF, GradosK;
	System.out.println("¿Cuantos grados centigrados desea convertir?");
	GradosC= sc.nextDouble();
	GradosF=(GradosC*9.0/5.0)+32;
	System.out.println("El equivalente en grados Fahrenheit es: " + GradosF);
	GradosK=(GradosC+273.15);
	System.out.println("Mientras que su equivalente en Temperatura Absoluta o grados Kelvin es:" + GradosK);
	}
}