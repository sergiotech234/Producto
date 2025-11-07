class Electronico extends Producto {
    private int Granatia;

    public Electronico(String nombre, double precio, int cantidad, int granatia) {
        super(nombre, precio, cantidad);
        Granatia = granatia;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Granatia: " + Granatia);
    }
}
