public class JugadorNoEncontrado extends Exception{

    public JugadorNoEncontrado(int id){
        super("✖️ No se encontro jugador con ID: " + id);
    }

    public JugadorNoEncontrado(String mensaje){
        super(mensaje);
    }
}
