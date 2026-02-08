import java.util.ArrayList;

public class Veterinaria {

    ArrayList<Mascota> listaMascotas;

    public Veterinaria() {
        listaMascotas = new ArrayList<>();
        //comentario2
    }

    public void agregarMascota(Mascota mascota) {
        listaMascotas.add(mascota);
    }

    public void mostrarMascotas() {
        System.out.println("=== Mascotas registradas ===");

        for (Mascota m : listaMascotas) {
            m.mostrarInfo();
            System.out.println("-------------------");
        }
    }
}
