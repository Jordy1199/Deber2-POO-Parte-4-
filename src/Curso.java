public class Curso {
    public String nombre;
    public String codigo;
    private int creditos;
    private int horas;

    public Curso(String nombre, String codigo, int creditos, int horas) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.creditos = creditos;
        this.horas = horas;
    }

    public void mostrarInfo() {
        System.out.println("Curso: " + nombre);
        System.out.println("Código: " + codigo);
        System.out.println("Créditos: " + creditos);
        System.out.println("Horas: " + horas);
    }
}
