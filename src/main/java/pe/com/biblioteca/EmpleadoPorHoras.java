package pe.com.biblioteca;

//Herencia permite reutilizar código
public class EmpleadoPorHoras extends Empleado{

    private int horasTrabajadas;
    private double pagoPorHora;

    public EmpleadoPorHoras(String nombre,String dni,  int horasTrabajadas, double pagoPorHora ) {
        super(nombre, dni);
        this.horasTrabajadas = horasTrabajadas;
        this.pagoPorHora = pagoPorHora;
    }

    @Override
    public double calcularSalario() {
        return horasTrabajadas * pagoPorHora;
    }
}
