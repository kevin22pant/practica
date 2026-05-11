import java.util.Scanner;
public class calculadoraSalario{
    public static void main(String[] args){
        Scanner entrada =  new
                Scanner(System.in);
        //variables
        String nombre;
        double horasTrabajadas;
        double pagoPorHora;
        double salarioBruto;
        double isr;
        double salarioFinal;

        //pedir datos
        System.out.println("ingrese el nombre del empleado: ");
        nombre =entrada.nextLine();
        System.out.println("ingrese horas trabajadas: ");
        horasTrabajadas = entrada.nextDouble();
        System.out.println("ingrese pago por hora: ");
        pagoPorHora = entrada.nextDouble();
        //calculos
        salarioBruto = horasTrabajadas * pagoPorHora;
        isr = salarioBruto * 0.10;
        salarioFinal = salarioBruto - isr;
        //mostrar resultados
        System.out.println("\n--- RESULTADOS----");
        System.out.println("Empleado: "+ nombre);
        System.out.println("Salario bruto: $"+ salarioBruto);
        System.out.println("isr (10%): $"+ isr);
        System.out.println("salario final: $"+ salarioFinal);
        //condición extra
        if(salarioFinal >12000){
            System.out.println("El empleado tiene un salario mayor a 12000. ");
        }
        entrada.close();
    }
}
