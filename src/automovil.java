public class automovil extends vehiculo {
    private int numeroPuertas;
    private String tipoCombustible;


    public automovil(String placa, String marca, String modelo, int año, double precioBase, int numeroPuertas, String tipoCombustible) {
        super(placa, marca, modelo, año, precioBase);
        this.numeroPuertas = numeroPuertas;
        this.tipoCombustible = tipoCombustible;
    }


    @Override
    public double CalcularPrecioFinal() {
        return 0;
    }
    public void listarinventario(){

    }
}
