public class ParteCompuesta extends Parte {
    double PrecioEnsamble;
    String Descripcion;

    
public ParteCompuesta (double PrecioEnsamble, String Descripcion, String numero, String nombre, double precio){
    super (numero,nombre,precio);
    this. PrecioEnsamble = PrecioEnsamble;
    this.Descripcion = Descripcion;
}



  public double PrecioEnsamble(){
        PrecioEnsamble = ((this.precio + this.PrecioEnsamble)*1.11);
        return PrecioEnsamble;
        }
}
