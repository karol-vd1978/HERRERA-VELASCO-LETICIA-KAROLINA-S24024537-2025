import java.util.Scanner;
public class OperacionesCirculo{
	public static void main (String args[]){
	Scanner sc=new Scanner(System.in);
	double Longitud=0, AreaCir=0, Pi=3.1416, r, d;
	System.out.println("Ingrese el valor del radio del circulo");
	r= sc.nextDouble();
	d=(r+r);
	System.out.println("El diametro del ciruclo es: " + d);
	Longitud=(2*Pi*r);
	System.out.println("La circuferencia tiene una longitud total de: " + Longitud);
	AreaCir=(Pi*(r*r));
	System.out.println("Teniendo un area total de: " + AreaCir);
	}
}
	
	
