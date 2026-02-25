public class Empleado {

    //Atributes
    protected String nombre;
    protected String salario;

    //Construct
    public Empleado (String nombre, String salario){
        this.nombre = nombre;
        this.salario = salario;
    }

    //ShowInfo
    public void calcularSalario() {
        System.out.println("Hola!, Empleado sin bono");   
        System.out.println("Nombre: " + this.nombre);   
        System.out.println("Salario: " + this.salario);
        System.out.println("\n");
    }
}