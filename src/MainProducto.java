public class MainProducto {
    public static void main(String[] args) {
        Alimento comida =new Alimento("yogurt",10,1,"07/11/2031");
        Electronico dispositivo = new Electronico("Tablet", 2000,600,8);

        System.out.println("=====Producto Electronico=====");
        dispositivo.mostrarInfo();

        System.out.println("=====Producto Alimento========");
        comida.mostrarInfo();
   }
}