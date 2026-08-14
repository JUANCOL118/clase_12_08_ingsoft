public class motocicleta extends vehiculo {
  private int cilindraje;

    public motocicleta(String placa, String marca, String modelo, int año, double precioBase, int cilindraje) {
        super(placa, marca, modelo, año, precioBase);
        this.cilindraje = cilindraje;

    }


    @Override
    public double CalcularPrecioFinal() {
        return 0;
    }
    public void listarinventario(){

    }
}
