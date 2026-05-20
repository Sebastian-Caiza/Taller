public class Tecnico extends Persona implements Calificable{

    private String tactica;
    private int añosExperiencia;
    private int partidosGanados;
    private int partidosTotales;
    private String equipo;

    public Tecnico(int id, String nombre, int edad, String nacionalidad, String tactica, int años, String equipo) {
        super(nombre, nacionalidad, edad, id);
        this.tactica = tactica;
        this.añosExperiencia = años;
        this.equipo = equipo;
        this.partidosGanados = 0;
        this.partidosTotales = 0;
    }

    public String getTactica(){return tactica;}

    public int getAñosExperiencia(){return añosExperiencia;}

    public int getPartidosGanados(){return partidosGanados;}

    public String getEquipo(){return equipo;}

    public double calcularEfectividad() {
        if (partidosTotales == 0) return 0.0;
        return ((double) partidosGanados / partidosTotales) * 100;
    }

    public boolean esExperimentado() {
        return añosExperiencia >= 10;
    }

    @Override
    public double calcularCalificacion() {
        double efectividad = calcularEfectividad();
        double bonusExp    = añosExperiencia * 0.1;
        return Math.min((efectividad / 10.0) + bonusExp, 10.0);
    }

    @Override
    public String getNivelRendimiento() {
        double c = calcularCalificacion();
        return c >= 7 ? "🏆 ÉLITE" : c >= 5 ? "COMPETENTE" : "⚠️ EN DESARROLLO";
    }

    @Override
    public String describir() {
        return "TÉCNICO: " + toString() + "Táctica: " + tactica + " | Experiencia: " + añosExperiencia + " años" + " | Equipo: " + equipo + "Efectividad: " + String.format("%.1f%%", calcularEfectividad()) + " — " + getNivelRendimiento();
    }


}
