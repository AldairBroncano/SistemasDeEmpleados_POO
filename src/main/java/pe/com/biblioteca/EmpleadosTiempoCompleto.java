package pe.com.biblioteca;

public class EmpleadosTiempoCompleto extends Empleado{

    private double sueldoMensual;


    public EmpleadosTiempoCompleto(String nombre, String dni,  double sueldoMensual) {
        super(nombre, dni); //
        this.sueldoMensual = sueldoMensual;
    }

    @Override
    public double calcularSalario() {
        return sueldoMensual;
    }




}
