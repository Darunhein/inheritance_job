public class Cilindrada extends Vehiculos {

    //Atributes
    protected int bono;

    //Construct Calling the parent
    public Cilindrada (String marca, String modelo, String topSpeed, int cilidraje) {
        
        super(marca, modelo, topSpeed);

        this.cilidraje = cilidraje;
    }

    //Override Method
    @Override
    public void ShowInfo() {
        System.out.println("Hola!, este es otro Vehiculo incluyendo el numero de cilindros");
        System.out.println("Marca: " + this.marca);   
        System.out.println("Modelo: " + this.modelo);   
        System.out.println("Velocidad Maxima: " + this.topSpeed);
        System.out.println("Numero de Cilindros: " + this.cilidraje);
    }
}