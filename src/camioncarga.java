public class camioncarga extends vehiculo{
    private double capaciadcarga;

    public camioncarga(double capaciadcarga) {
        this.capaciadcarga = capaciadcarga;
    }

    public camioncarga(String placa, String marca, String modelo, int año, double precioBase, double capaciadcarga) {
        super(placa, marca, modelo, año, precioBase);
        this.capaciadcarga = capaciadcarga;
    }

    @Override
    public double CalcularPrecioFinal() {
        return 0;
    }
    public void listarinventario(){
    }
}
