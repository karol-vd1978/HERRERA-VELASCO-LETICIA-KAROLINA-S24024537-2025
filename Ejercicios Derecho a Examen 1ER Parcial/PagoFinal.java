import java.util.Scanner;
public class PagoFinal{
	public static void main (String args[]){
	Scanner sc=new Scanner(System.in);
	double MontoCompra, MontoFinal, Descuento;
	System.out.println("Ingrese el monto de compra:");
	MontoCompra= sc.nextDouble();
	Descuento=(MontoCompra*0.15);
	MontoFinal=(MontoCompra-Descuento);
	System.out.println("Usted debe pagar un total de " +MontoFinal+ " pesos por aplicar el 15% de descuento en su compra. !Regrese pronto¡");
	}
}