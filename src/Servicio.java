public class Servicio {
  private static int contador = 0;
  private int id;
  private TipoServicio tipo;
  private String descripcion;
  private int duracionMinutos;
  private double precio;

  public Servicio(TipoServicio tipo, String descripcion, int duracionMinutos, double precio) {
    this.id = ++contador;
    this.tipo = tipo;
    this.descripcion = descripcion;
    this.duracionMinutos = duracionMinutos;
    this.precio = precio;
  }

  public int getId() { return id; }
  public TipoServicio getTipo() { return tipo; }
  public void setTipo(TipoServicio tipo) { this.tipo = tipo; }
  public String getDescripcion() { return descripcion; }
  public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
  public int getDuracionMinutos() { return duracionMinutos; }
  public void setDuracionMinutos(int duracionMinutos) { this.duracionMinutos = duracionMinutos; }
  public double getPrecio() { return precio; }
  public void setPrecio(double precio) { this.precio = precio; }

  public static double calcularPrecioConIVA(Servicio s) {
    return s.precio * 1.21;
  }

  public boolean esServicioLargo() {
    return duracionMinutos > 60;
  }

  public void mostrarDatos() {
    System.out.println(this);
  }

  @Override
  public String toString() {
    return "Servicio ID: " + id + ", Tipo: " + tipo + ", Descripción: " + descripcion +
        ", Duración: " + duracionMinutos + " minutos, Precio: $" + precio;
  }
}
