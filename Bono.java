public class Bono extends Empleado {

    //Atributes
    protected int bono;

    //Construct Calling the parent
    public bono (String nombre, String salario, int bono) {
        
        super(nombre, salario);

        this.bono = bono;
    }

    //Override Method
    @Override
    public void calcularSalario() {
        System.out.println("Hola!, Empleado con bono");   
        System.out.println("Nombre: " + this.nombre);   
        System.out.println("Salario: " + this.salario);
        System.out.println("Bono: " + this.bono);
        System.out.println("\n");
    }
}