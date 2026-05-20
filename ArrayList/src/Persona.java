abstract class Persona {

    private String nombre, nacionalidad;
    private int edad, id;

    public Persona(String nombre, String nacionalidad, int edad, int id){

    if ( nombre == null || nombre.trim().isEmpty()){
        throw new IllegalArgumentException("El nombre no puede estar vacio");
    }

    if (edad < 0 || edad >120){
        throw new IllegalArgumentException("Edad invalida: " + edad);
    }

    this.nombre = nombre;
    this.edad= edad;
    this.nacionalidad = nacionalidad;
    this.id = id;

    }

    public String getNombre(){
        return nombre;
    }

    public void setNombre(String nombre){
        if (nombre == null || nombre.trim().isEmpty()){
            throw  new IllegalArgumentException("Nombre invalido");
        }
        this.nombre = nombre;
    }

    public int getEdad(){return edad;}

    public void setEdad(int edad){
        if (edad < 0 || edad > 120){
            throw new IllegalArgumentException("Edad invalida");
        }
        this.edad = edad;
    }

    public int getId(){return id;}

    public String getNacionalidad(){return nacionalidad;}

    abstract String describir();

    public  String toString(){
        return "[ID:" + id + "] " + nombre + " (" + edad + " años) — " + nacionalidad;
    }

}
