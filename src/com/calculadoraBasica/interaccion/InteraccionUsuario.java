package com.calculadoraBasica.interaccion;
import com.calculadoraBasica.util.OperacionesMatem;
import java.util.Scanner;


 public class InteraccionUsuario{
    public static void main (String[] args){

        Scanner obtener = new Scanner(System.in);
        OperacionesMatem oper = new OperacionesMatem();

        System.out.println("----Calculadora---- ");

        System.out.println("Ingrese el primer digito: ");
        long num1= obtener.nextLong();

        System.out.println("Ingrese el segundo digito: ");
        long num2= obtener.nextLong();

        System.out.println("Ingrese el tercer digito: ");
        long num3= obtener.nextLong();

        System.out.println("Selecciona la operacion que deseas realizar (suma, sumaTrescifras, resta, multiplicacion, multiplicacionTrescifras, division): ");

        String operacion= obtener.next();

        long resultado= 0;

        switch (operacion){
            case "suma":
                resultado= oper.sumar(num1,num2);
                break;
            case "sumaTrescifras":
                resultado= oper.sumaTrescifras(num1,num2,num3);
                break;

            case "resta":
                resultado= oper.restar(num1,num2);
                break;

            case "multiplicacion":
                resultado= oper.multiplicar(num1,num2);
                break;

            case "multiplicacionTrescifras":
                resultado= oper.multiplicacionTrescifras(num1,num2,num3);
                break;

            case "division":
                resultado= oper.dividir(num1,num2);
                break;

            default:
                System.out.println("Operación invalida. ¡Intente nuevamente! ");
                break;
        }
        System.out.println("Resultado operacion: " + resultado);
    }
}