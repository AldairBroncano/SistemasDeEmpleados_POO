package pe.com.biblioteca;

public class Main {
    public static void main(String[] args) {

        Empleado emp1 = new EmpleadosTiempoCompleto( "Juan", "732029826", 1900);

        Empleado emp2 = new EmpleadoPorHoras("Aldair", "79839283", 8, 10);


        System.out.println(emp1.getNombre() + " gana: " + emp1.calcularSalario() + "al mes");
        System.out.println( emp2.getNombre() + " gana: " + emp2.calcularSalario() + "al día");






    }



}