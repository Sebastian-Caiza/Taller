public class Jugador extends Persona implements Calificable, Exportable{

    private String posicion, equipo;
    private int dorsal, goles, asistencias, minutosJugados;

    public Jugador(String nombre, String nacionalidad, int edad, int id, String posicion, String equipo, int dorsal){
        super(nombre, nacionalidad, edad, id);

        if (dorsal < 1 || dorsal > 99 ){
            throw new IllegalArgumentException("Dorsal Invalida: " + dorsal);
            }

        this.posicion = posicion;
        this.dorsal = dorsal;
        this.equipo = equipo;
        this.goles = 0;
        this.asistencias = 0;
        this.minutosJugados = 0;
    }

    public int getGoles() { return goles;}

    public void setGoles(int goles) {
        if (goles < 0) throw new IllegalArgumentException("Goles no puede ser negativo");
        this.goles = goles;
    }
    public int    getDorsal()         {return dorsal;}

    public int    getAsistencias()    {return asistencias;}

    public String getPosicion()       {return posicion;}

    public String getEquipo()         {return equipo;}

    public int    getMinutosJugados() {return minutosJugados;}

    public double calcularGolesP90() {
        if (minutosJugados == 0) return 0.0;
        return ((double) goles / minutosJugados) * 90;
    }

    public boolean esTitular() {
        return minutosJugados > 45;
    }

    @Override
    public double calcularCalificacion() {
        double calif = (goles * 3.0)
                + (asistencias * 1.5)
                + ((minutosJugados / 90.0) * 0.5);
        return Math.min(calif, 10.0);
    }

    @Override
    public String getNivelRendimiento() {
        double c = calcularCalificacion();
        if (c >= 8) return "⭐ ESTRELLA";
        if (c >= 6) return "✅ BUENO";
        if (c >= 4) return "⚠️ REGULAR";
        return "❌ BAJO";
    }

    @Override
    public String exportarDatos() {
        return "Jugador: " + getNombre() + " | Equipo: " + equipo
                + " | Goles: " + goles + " | Calif: "
                + String.format("%.2f", calcularCalificacion());
    }

    @Override
    public String exportarCSV() {
        return getId() + "," + getNombre() + ","
                + getNacionalidad() + "," + posicion + ","
                + dorsal + "," + goles + ","
                + asistencias + "," + equipo;
    }

    // OVERRIDE de Persona — POLIMORFISMO
    @Override
    public String describir() {
        return "⚽ JUGADOR: " + toString()
                + "\n   Posición: " + posicion
                + " | Dorsal: #" + dorsal
                + " | Equipo: " + equipo
                + "\n   Goles: " + goles
                + " | Asistencias: " + asistencias
                + " | Minutos: " + minutosJugados
                + "\n   Calificación: " + String.format("%.2f", calcularCalificacion())
                + " — " + getNivelRendimiento();
    }



}
