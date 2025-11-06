public class Main {
    Parte partes = new Parte("frenos", "111", 850);
    ParteSimple partesimple = new ParteSimple("plumillas", "22", 700);
    ParteCompuesta partecompuesta = new ParteCompuesta(200, "Timon en cuero", "33", "timon", 10000);
    public void main(String[] args) {
        System.out.println(partes.getprecio());
        System.out.println(partesimple.getprecio());
        System.out.print(partecompuesta.getprecio());
    }

}