package com.calculadoraBasica.util;

public class OperacionesMatem {

        //Metodos dos numeros
        public long sumar(long num1, long num2){
            return num1 + num2;
        }

        public long sumaTrescifras(long num1, long num2, long num3){
            return num1 + num2 + num3;
        }

        public long restar (long num1, long num2){
            return num1 - num2;
        }

        public long multiplicar(long num1, long num2){
            return num1 * num2;
        }

        public long multiplicacionTrescifras(long num1, long num2, long num3){
             return num1 * num2 * num3;
        }

        public long dividir (long num1, long num2){
            if (num2==0){
                //Excepción para errores matemáticos
                throw new ArithmeticException("Error: No se puede dividir entre cero");
            }

            return num1 / num2;
        }


}