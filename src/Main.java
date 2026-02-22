import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    private Map<Integer, Ubicacion> ubicaciones = new HashMap<>();

    public Main() {
        // a) Inicializar ubicaciones
        ubicaciones.put(0, new Ubicacion(0, "Estás sentado en la clase de programación"));
        ubicaciones.put(1, new Ubicacion(1, "Estás en la cima de una montaña"));
        ubicaciones.put(2, new Ubicacion(2, "Estás bañándote en la playa"));
        ubicaciones.put(3, new Ubicacion(3, "Estás dentro de un edificio muy alto"));
        ubicaciones.put(4, new Ubicacion(4, "Estás de pie en un puente"));
        ubicaciones.put(5, new Ubicacion(5, "Estás en un bosque"));

        // b) Configurar salidas según el mapa lógico
        // Montaña (1)
        ubicaciones.get(1).addExit("N", 5);
        ubicaciones.get(1).addExit("E", 3);
        ubicaciones.get(1).addExit("O", 2);
        ubicaciones.get(1).addExit("S", 4);

        // Playa (2)
        ubicaciones.get(2).addExit("N", 5);

        // Edificio (3)
        ubicaciones.get(3).addExit("O", 1);

        // Puente (4)
        ubicaciones.get(4).addExit("N", 1);
        ubicaciones.get(4).addExit("O", 2);

        // Bosque (5)
        ubicaciones.get(5).addExit("S", 1);
        ubicaciones.get(5).addExit("O", 2);

        // MEJORA: Añadir salida "Q" a todas las ubicaciones (excepto la 0) automáticamente
        for (Ubicacion u : ubicaciones.values()) {
            if (u.getId() != 0) {
                u.addExit("Q", 0);
            }
        }
    }

    public static void main(String[] args) {
        Main juego = new Main();
        Scanner sc = new Scanner(System.in);

        int ubicacionActual = 1;

        while (true) {
            // Si llegamos a la ubicación 0, terminamos (Q)
            if (ubicacionActual == 0) {
                break;
            }

            Ubicacion actual = juego.ubicaciones.get(ubicacionActual);
            System.out.println(actual.getDescripcion());

            // Mostrar salidas válidas
            Map<String, Integer> salidas = actual.getExits();
            System.out.print("Tus salidas válidas son ");
            System.out.println(String.join(", ", salidas.keySet()));

            // Leer entrada del usuario
            System.out.print("INPUT: ");
            String direccion = sc.nextLine().toUpperCase();

            if (salidas.containsKey(direccion)) {
                int proximoId = salidas.get(direccion);
                if (juego.ubicaciones.containsKey(proximoId)) {
                    ubicacionActual = proximoId;
                } else {
                    System.out.println("No puedes ir a ese lugar.");
                }
            } else {
                System.out.println("No puede ir en esa dirección");
            }
        }

        sc.close();
    }
}
