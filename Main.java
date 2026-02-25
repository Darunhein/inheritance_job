public class Main {
    public static void main (String[]args) {
        
        Empleado jose = new Empleado ("Jose", "$3k a la semana");
        jose.calcularSalario();
        Bono juan = new Bono("juan", "$3k a la semana", 1000);
        juan.calcularSalario();
    }
}