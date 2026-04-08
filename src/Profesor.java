public class Profesor {
    public String nombre;
    public String especialidad;
    private int edad;
    private double salario;

    public Profesor(String nombre, String especialidad, int edad, double salario) {
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.edad = edad;
        this.salario = salario;
    }

    public void mostrarInfo() {
        System.out.println("Profesor: " + nombre);
        System.out.println("Especialidad: " + especialidad);
        System.out.println("Edad: " + edad);
        System.out.println("Salario: " + salario);
    }
}
