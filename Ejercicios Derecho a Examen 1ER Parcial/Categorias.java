import java.util.Scanner;
public class Categorias{
	public static void main (String args[]){
	Scanner sc=new Scanner(System.in);
	int Categoria;
	double Ganancia=0, HorasT,  SalarioAct, DescuentoS, Sub=0 , SalarioFinal;
	System.out.println("!BIENVENID@ EMPLEAD@ DE COLORED IN¡");
	System.out.println("¿A que categoria perteneces?");
	System.out.println("1");
	System.out.println("2"); 
	System.out.println("3"); 
	System.out.println("4"); 
	System.out.println("Eligela: ");
	Categoria= sc.nextInt();
	System.out.println("¿Cuantas horas haz trabajado?");
	HorasT= sc.nextDouble();
	
	
	switch (Categoria) {
	  case 1:
		Ganancia= 20000;
	  break;
	  case 2:
		Ganancia= 15000;
	  break;
	  case 3: 
		Ganancia=10000;
	  break;
	  case 4:
		Ganancia=7500;
	  break;
	  default:
		System.out.println("La categoria que seleccionaste no es valida. Por favor elige de nuevo.");
	}

	SalarioAct=(Ganancia*HorasT);
	DescuentoS=(SalarioAct*0.072);
	if (SalarioAct<1000000) {
		Sub=SalarioAct*0.15;
	}
	
	System.out.println("El emplead@ cuenta con los siguientes datos: ");
	System.out.println("Pertenece a la categoria: " + Categoria + " .");
	System.out.println("Trabajo un total de " + HorasT + " horas con un pago base de " + Ganancia);
	System.out.println("Teniendo un salario actual de: " +SalarioAct);
	System.out.println("El descuento que se le aplica es de: " +DescuentoS);
	System.out.println("Obteniendo un subsidio de: " +Sub);
	SalarioFinal=(SalarioAct-DescuentoS+Sub);
	System.out.println("Generando al final un nuevo salario de: " +SalarioFinal);
	}
}

	
	 
	