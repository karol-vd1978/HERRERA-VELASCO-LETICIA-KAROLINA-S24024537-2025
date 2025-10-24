import java.util.Scanner;
public class Inversiones{
	public static void main (String args[]){
	Scanner sc=new Scanner(System.in);
	double Capital, Mensualidad, TotalCapital;
	System.out.println("¡BIENVENIDO A BANCO INAY!");
	System.out.println("¿Cuanto capital desea invertir?");
	Capital= sc.nextDouble();
	Mensualidad=(Capital*0.02);
	System.out.println("Obtuvo una ganancia del: " +Mensualidad);
	TotalCapital=(Capital+Mensualidad);
	System.out.println("Por eso mismo usted obtendra un total de:" +TotalCapital+ " pesos por el mes que invirtio su dinero. ¡Felicidades!");
	}
}