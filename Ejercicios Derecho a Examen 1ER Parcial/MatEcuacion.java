import java.util.Scanner;
public class MatEcuacion{
	public static void main (String args[]){
	Scanner sc=new Scanner(System.in);
	double A1, B2, C3, Discriminador, RaizX1, RaizX2;
	System.out.println("¿Cuanto vale A?");
	A1= sc.nextDouble();
	System.out.println("¿Cuanto vale B?");
	B2= sc.nextDouble();
	System.out.println("¿Cuanto vale C?");
	C3= sc.nextDouble();
	
	if (A1==0) {
		System.out.println("Se genero un error, A1 no cumple con los requisitos de la ecuacion");
	}else{
		Discriminador=B2*B2-4*A1*C3;

	  if(Discriminador>=0){
		RaizX1=(-B2 + Math.sqrt(Discriminador)) / (2*A1);
		RaizX2=(-B2 - Math.sqrt(Discriminador)) / (2*A1);
		System.out.println("La raiz 1 es de: "+ RaizX1);
		System.out.println("Mientras que la raiz 2 es de: " + RaizX2);
	else if (Discriminador==0){
		System.out.println("Dentro de la ecuacion se encontraron que las raices son iguales");
	}
}