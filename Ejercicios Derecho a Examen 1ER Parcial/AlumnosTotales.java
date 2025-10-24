import java.util.Scanner;
public class AlumnosTotales{
	public static void main (String args[]){
	Scanner sc=new Scanner(System.in);
	int TotalMujeres, TotalHombres, TotalAlumnos;
	double PHombres, PMujeres;
	System.out.println("¿Cuantas mujeres tiene como alumnas?");
	TotalMujeres= sc.nextInt();
	System.out.println("¿Cuantos hombres tiene como alumnos?");
	TotalHombres= sc.nextInt();
	TotalAlumnos=TotalMujeres+TotalHombres;
	System.out.println("Tiene un total de: " +TotalAlumnos+ " alumnados");
	PMujeres=(TotalMujeres*100/TotalAlumnos);
	System.out.println("Que genera un porcentaje de mujeres del: " +PMujeres+ " %");
	PHombres=(TotalHombres*100/TotalAlumnos);
	System.out.println("Y un porcentaje de hombres del: " +PHombres+ " %");
	}
}
	
	
	