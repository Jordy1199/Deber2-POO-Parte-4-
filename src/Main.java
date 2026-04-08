public class Main {
    public static void main(String[] args) {

        Estudiante e1 = new Estudiante("Juan", 20, "Sistemas", 8.5);
        Curso c1 = new Curso("Programación", "INF101", 5, 80);
        Profesor p1 = new Profesor("Carlos", "Programación", 40, 1200);

        System.out.println("\n====Curso====");
        c1.mostrarInfo();

        System.out.println("\n====Profesor====");
        p1.mostrarInfo();

        System.out.println("====Estudiante====");
        e1.mostrarInfo();

        if (e1.aprobar()) {
            System.out.println("\nEl estudiante aprobó");
        } else {
            System.out.println("\nEl estudiante no aprobó");
        }
    }
}
