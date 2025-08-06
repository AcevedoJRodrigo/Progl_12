import java.time.LocalDateTime;

public class Turno {
  private static int contador = 0;
  public static final int MAX_TURNOS_DIARIOS = 5;

  private int id;
  private LocalDateTime fechaHora;
  private EstadoTurno estado;
  private Mascota mascota;
  private Servicio servicio;

  public Turno(LocalDateTime fechaHora, EstadoTurno estado, Mascota mascota, Servicio servicio) {
    this.id = ++contador;
    this.fechaHora = fechaHora;
    this.estado = estado;
    this.mascota = mascota;
    this.servicio = servicio;
  }

  public int getId() { return id; }
  public LocalDateTime getFechaHora() { return fechaHora; }
  public void setFechaHora(LocalDateTime fechaHora) { this.fechaHora = fechaHora; }
  public EstadoTurno getEstado() { return estado; }
  public void setEstado(EstadoTurno estado) { this.estado = estado; }
  public Mascota getMascota() { return mascota; }
  public void setMascota(Mascota mascota) { this.mascota = mascota; }
  public Servicio getServicio() { return servicio; }
  public void setServicio(Servicio servicio) { this.servicio = servicio; }

  public boolean esTurnoActivo() {
    return estado == EstadoTurno.PROGRAMADO;
  }

  public void mostrarDatos() {
    System.out.println(this);
  }

  @Override
  public String toString() {
    return "Turno ID: " + id + ", Fecha y hora: " + fechaHora + ", Estado: " + estado +
        "\nMascota: [" + mascota + "]\nServicio: [" + servicio + "]";
  }
}
