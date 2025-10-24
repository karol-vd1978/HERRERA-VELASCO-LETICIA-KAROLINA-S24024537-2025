import java.util.Scanner;
public class Medidas{
	public static void main (String args[]){
	Scanner sc=new Scanner(System.in);
	double Metros, Pies, Pulgadas;
	System.out.println("Ingresa el total de metros que se desean convertir");
	Metros= sc.nextDouble();
	Pies= (Metros*3.281);
	Pulgadas= (Metros*39.37);
	System.out.println("Se tiene un total de:" + Metros + " metros");
	System.out.println("Que equivalen a:" + Pies + " pies");
	System.out.println("Y tambien equivalen a un total de:" + Pulgadas + " pulgadas");
	}
}