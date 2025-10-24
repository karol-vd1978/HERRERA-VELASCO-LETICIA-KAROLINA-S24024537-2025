import java.util.Scanner;
public class Edades{
	public static void main (String args[]){
	Scanner sc=new Scanner(System.in);
	int Edad=0, AñoNacimiento;
	System.out.println("¿En que año nacio usted?");
	AñoNacimiento= sc.nextInt();
	Edad=(2025-AñoNacimiento);
	System.out.println("Usted tiene: " +Edad+ " años");
	}
}