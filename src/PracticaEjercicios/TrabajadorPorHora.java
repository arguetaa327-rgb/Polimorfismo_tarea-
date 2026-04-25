package PracticaEjercicios;

public class TrabajadorPorHora extends Trabajador {
    private int horasTrabajadas;
    private double pagoPorHora;

    public TrabajadorPorHora(int horasTrabajadas, double pagoPorHora) {
        this.horasTrabajadas = horasTrabajadas;
        this.pagoPorHora = pagoPorHora;
    }

    @Override
    public double calcularPago() {
        return horasTrabajadas * pagoPorHora;
    }
}