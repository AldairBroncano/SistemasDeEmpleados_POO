package pe.com.biblioteca;

public abstract class Empleado {

    //encapsulamiento con private, protege los datos y se accede de forma controlada
    //se accede mediate getters
    private String nombre;
    private String dni;


    public Empleado(String nombre, String dni) {
        this.nombre = nombre;
        this.dni = dni;

    }

    //Metodo abstracto (no tiene implementacion)
    public abstract double calcularSalario();


    public String getNombre(){
        return  nombre;
    }

    public String getDni(){
        return dni;
    }




}
