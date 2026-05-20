public interface Calificable {

    double calificacion_maxima = 10.0;
    double calificacion_minima = 10.0;

    double calcularCalificacion();
    String getNivelRendimiento();

    default boolean superPromedioMundial(){
        return  calcularCalificacion() >= 6.0;
    }

}
