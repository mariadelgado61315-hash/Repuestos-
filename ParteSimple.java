public class ParteSimple extends Parte {

   
public ParteSimple ( String numero, String nombre, double precio){
    super (numero,nombre,precio);
    
    }
    public double preciobase(){
        precio = (this.precio *1.08);
        return precio;
    }
}
