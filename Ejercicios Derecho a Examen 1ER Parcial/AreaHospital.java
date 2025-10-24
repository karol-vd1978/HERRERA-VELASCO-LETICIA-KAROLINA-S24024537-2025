import java.util.Scanner;
public class AreasHospital{
	public static void main (String args[]){
	Scanner sc=new Scanner(System.in);
	double Ginecologia, Pediatria, Traumatologia, PresupuestoArea;
	System.out.println("¿De cuanto es el presupuesto anual que esta destinado para el hospital?");
	PresupuestoArea= sc.nextDouble();
	System.out.println("En un momento se calcuara que porcentaje le corresponde a cada area.");
	Ginecologia=(PresupuestoArea*0.40);
	System.out.println("El monto total que esta destinado para el area de Ginecologia es de: " + Ginecologia + " pesos");
	Pediatria=(PresupuestoArea*0.30);
	Traumatologia=(PresupuestoArea*0.30);
	System.out.println("Mientras que a las areas de Pediatria y Traumatologia les corresponde un monto total de: " + Pediatria + " y " + Traumatologia + " pesos.");
	}
}