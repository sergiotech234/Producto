class Alimento extends Producto {
    private String fechadecaducidad;

    public Alimento(String nombre, double precio, int cantidad, String fechadecaducidad) {
        super(nombre, precio, cantidad);
        this.fechadecaducidad = fechadecaducidad;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("fechadecaducidad: " + fechadecaducidad);
    }
}
