
package lab01_sg_sg_cm;

import java.util.Scanner;

public class Lab01_SG_SG_CM {
    public static void main(String[] args) {
   int num,ds,dm,mes,año,HH,MM,SS;
   String palabra, FRANJA;
   
    Scanner leer = new Scanner (System.in);
    System.out.println("Ingrese un numero de 8 digitos");
    num=leer.nextInt(); 
    if ( 9999999< num & num <100000000) {
        System.out.println("Ingrese una palabra para incluirla en su contraseña: ");
        leer.nextLine();
        palabra = leer.nextLine();
        System.out.println("Ingrese el dia de la semana teniendo en cuenta que Lunes = 1 y Domingo = 7 ");
        ds=leer.nextInt();
        System.out.println("ingrese unicamente los dos ultimos digitos del año actual, ejemplo si es 2025 unicamente ingresar (25): ");
        año=leer.nextInt();
        System.out.println("Ingrese el numero del mes actual teniendo en cuenta que Enero=1 y Diciembre=12 ");
        mes=leer.nextInt();
        System.out.println("Ingrese el numero del dia del mes (1-31) ");
        dm=leer.nextInt();
        System.out.println("Ingrese la hora actual de acuerdo al reloj, es decir de 1 a 12  ");
        HH=leer.nextInt();
        System.out.println("Ingrese el/los minutos actules de 1 a 59 ");
        MM=leer.nextInt();
        System.out.println("Ingrese el/los segundos actuales de 1 a 59");
        SS=leer.nextInt();
        System.out.println("Ingrese la franja horaria ej: p.m. , a.m. y m.: ");
        leer.nextLine();
        FRANJA = leer.nextLine();
        
    }else { 
        System.out.println("Numero invalido "); //Pueba del push para ver si le sale a mi bb guevara 
    } 
    
    
    

    }
}

