import java.time.LocalDateTime;

public class Main {

  public static Mascota buscarMascotaPorNombre(Mascota[] mascotas, String nombre) {
    for (Mascota m : mascotas) {
      if (m != null && m.getNombre().equalsIgnoreCase(nombre)) {
        return m;
      }
    }
    return null;
  }

  public static int contarMascotasPorEspecie(Mascota[] mascotas, Especie especie) {
    int contador = 0;
    for (Mascota m : mascotas) {
      if (m != null && m.getEspecie() == especie) {
        contador++;
      }
    }
    return contador;
  }

  public static void main(String[] args) {
    Mascota[] mascotas = new Mascota[5];
    mascotas[0] = new Mascota("Luna", Especie.PERRO, "Caniche", 4, "Sofía");
    mascotas[1] = new Mascota("Milo", Especie.GATO, "Siames", 2, "Laura");
    mascotas[2] = new Mascota("Toby", Especie.PERRO, "Labrador", 5, "Juan");
    mascotas[3] = new Mascota("Simba", Especie.GATO, "Mestizo", 3, "Ana");
    mascotas[4] = new Mascota("Pepe", Especie.OTRO, "Conejo", 1, "Pedro");

    Servicio s1 = new Servicio(TipoServicio.BANO, "Baño simple", 30, 1500);
    Servicio s2 = new Servicio(TipoServicio.CORTE_DE_PELO, "Corte básico", 45, 2000);
    Servicio s3 = new Servicio(TipoServicio.LIMPIEZA_OIDOS, "Limpieza completa", 20, 800);
    Servicio s4 = new Servicio(TipoServicio.BANO, "Baño deluxe", 75, 2500);

    Turno[] turnos = new Turno[10];
    int[] turnosPorDia = new int[31];
    int turnoIndex = 0;

    for (int i = 0; i < 10; i++) {
      int dia = 10;

      if (turnosPorDia[dia] < Turno.MAX_TURNOS_DIARIOS) {
        Mascota m = mascotas[i % 5];
        Servicio s = (i % 2 == 0) ? s1 : s4;
        EstadoTurno estado = (i % 3 == 0) ? EstadoTurno.PROGRAMADO :
            (i % 3 == 1) ? EstadoTurno.CANCELADO :
                EstadoTurno.REALIZADO;

        turnos[turnoIndex] = new Turno(LocalDateTime.of(2025, 8, dia, 9 + i, 0), estado, m, s);
        turnosPorDia[dia]++;
        turnoIndex++;
      }
    }

    for (Turno t : turnos) {
      if (t != null) {
        t.mostrarDatos();
        System.out.println("Turno activo: " + t.esTurnoActivo());
        System.out.println("Servicio largo: " + t.getServicio().esServicioLargo());
        System.out.println("Precio con IVA: $" + Servicio.calcularPrecioConIVA(t.getServicio()));
        System.out.println("---------------------------");
      }
    }

    Mascota buscada = buscarMascotaPorNombre(mascotas, "Luna");
    if (buscada != null) {
      System.out.println("Mascota encontrada:");
      buscada.mostrarDatos();
    }

    int perros = contarMascotasPorEspecie(mascotas, Especie.PERRO);
    System.out.println("Cantidad de perros: " + perros);

    int programados = 0, cancelados = 0, realizados = 0;
    for (Turno t : turnos) {
      if (t != null) {
        switch (t.getEstado()) {
          case PROGRAMADO: programados++; break;
          case CANCELADO: cancelados++; break;
          case REALIZADO: realizados++; break;
        }
      }
    }
    System.out.println("Programados: " + programados + ", Cancelados: " + cancelados + ", Realizados: " + realizados);
  }
}
