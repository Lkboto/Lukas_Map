import java.util.HashMap;
import java.util.Map;

public class Ubicacion {
    private final int id;
    private final String descripcion;
    private final Map<String, Integer> exits;

    public Ubicacion(int id, String descripcion) {
        this.id = id;
        this.descripcion = descripcion;
        this.exits = new HashMap<>();
    }

    public int getId() {
        return id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public Map<String, Integer> getExits() {
        return exits;
    }

    public void addExit(String direccion, int idUbicacion) {
        exits.put(direccion.toUpperCase(), idUbicacion);
    }
}