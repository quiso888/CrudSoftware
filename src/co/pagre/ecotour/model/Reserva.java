package co.pagre.ecotour.model;

public class Reserva {
    private int idReserva;
    private String cliente;
    private String fecha;
    private int cantidadPersonas;
    private String idiomaGuia;
    private String estado;

    public Reserva(int idReserva, String cliente, String fecha, int cantidadPersonas, String idiomaGuia) {
        this.idReserva = idReserva;
        this.cliente = cliente;
        this.fecha = fecha;
        this.cantidadPersonas = cantidadPersonas;
        this.idiomaGuia = idiomaGuia;
        this.estado = "ACTIVA";
    }

    // Getters y Setters
    public int getIdReserva() { return idReserva; }
    public String getCliente() { return cliente; }
    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }
    public int getCantidadPersonas() { return cantidadPersonas; }
    public void setCantidadPersonas(int cantidadPersonas) { this.cantidadPersonas = cantidadPersonas; }
    public String getIdiomaGuia() { return idiomaGuia; }
    public void setIdiomaGuia(String idiomaGuia) { this.idiomaGuia = idiomaGuia; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}