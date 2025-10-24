import java.util.Scanner;
public class Comisiones{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
	double Ventas=0, Comisiones, TotalObtenido=0;
	System.out.println("A continuacion se calcularan las comisiones del vendedor por sus 4 ventas");
	
	for (int NumVenta=1; NumVenta <= 4; NumVenta++) {
		System.out.println("Ingrese el valor de la venta " + NumVenta);
		Ventas= sc.nextDouble();
	
	if (Ventas <= 10000000)
		Comisiones= (Ventas*0.02);
	else
	   if((Ventas > 10000000) && (Ventas < 15000000))
		Comisiones= (Ventas*0.04);
	else
	    	Comisiones=(Ventas*0.10);

	
	TotalObtenido = Comisiones;
	System.out.println("Comisiones por venta " + NumVenta + " $" + Comisiones);
	System.out.println("El trabajador gano un total de: " + TotalObtenido + " con base a las 4 ventas realizadas.");
	}
    }
}