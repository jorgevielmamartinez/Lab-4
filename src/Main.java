//¡¡¡Explicacion del UML!!
//Como vemos hay una clase de la cual heredan metodos 2 sub clases(Gato y Perro) de la clase padre que es Mascota(se usa el super)
//Los atributos de la clase padre estan protected,para que las sub clases puedan acceder a los atributos de estos
//Las subclases tienen su propio atributo principal y sacan los del padre mediante el constructor llamando al constructor de Mascota

class Mascota{
    protected String nombre;
    protected int edad;
    public Mascota(String nombre,int edad){
        this.nombre=nombre;
        this.edad=edad;
    }
    public void hacerSonido(boolean a){
      if (a==true){
          System.out.println("WOOOF...");
      }else{
          System.out.println("Miau...");
      }
    }
    public void mostrarInfo(){
        System.out.println("Nombre de la mascota: "+nombre);
        System.out.println("Edad de la mascota: "+edad);
    }
}
class Perro extends Mascota{
   private String raza;
   public Perro(String raza,String nombre,int edad){
       super(nombre,edad);
       this.raza=raza;
   }
   public void hacerSonido(){
       super.hacerSonido(true);
   }
   public void mostrarInfo(){
       super.mostrarInfo();
       System.out.println("Raza:"+raza);
   }
}
class Gato extends Mascota{
    private boolean esDeInterior;
    public Gato(boolean esDeInterior,String nombre,int edad){
        super(nombre,edad);
        this.esDeInterior=esDeInterior;
    }
    public void hacerSonido(){
        super.hacerSonido(false);
    }
    public void mostrarInfo(){
        super.mostrarInfo();
        if(esDeInterior==true){
            System.out.println("La mascota es de interior");
        }else {
            System.out.println("La mascota no es de interior");
        }
    }
}

class Main{
    public static void main(String[] args){
        Perro perro=new Perro("Pitbull","ElPibe",6);
        Gato gato=new Gato(true,"Lusa",7);
        System.out.println("---INFORMACION DEL PERRO----");
        perro.mostrarInfo();
        perro.hacerSonido();
        System.out.println("---INFORMACION DEL GATO---");
        gato.mostrarInfo();
        gato.hacerSonido();
    }
}