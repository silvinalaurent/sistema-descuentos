package descuentos;

public class Cliente {

    private String nombre;
    private boolean premium;

    public Cliente(String nombre, boolean premium) {
        this.nombre = nombre;
        this.premium = premium;
    }

    public String getNombre() {
        return nombre;
    }

    public boolean isPremium() {
        return premium;
    }
}
