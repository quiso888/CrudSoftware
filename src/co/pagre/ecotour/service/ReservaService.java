package co.pagre.ecotour.service;

import co.pagre.ecotour.model.Reserva;
import java.util.ArrayList;
import java.util.List;

public class ReservaService {
    private final List<Reserva> baseDatos;
    private final int LIMITE_CARGA_AMBIENTAL = 25;
    private int secuenciaId = 1000; // Generador automático de IDs (Inicia en 1000)

    public ReservaService() {
        this.baseDatos = new ArrayList<>();
        // Datos pre-cargados
        baseDatos.add(new Reserva(generarId(), "Carlos Mendoza", "2026-06-20", 12, "Español"));
        baseDatos.add(new Reserva(generarId(), "Alice Johnson", "2026-06-21", 8, "Inglés"));
    }

    private int generarId() {
        secuenciaId++;
        return secuenciaId;
    }

    // CREATE - Ahora el servicio asigna el ID y retorna la Reserva creada
    public Reserva registrarReserva(String cliente, String fecha, int pax, String idioma) throws Exception {
        if (pax > LIMITE_CARGA_AMBIENTAL) {
            throw new Exception("[ALERTA CRÍTICA] Capacidad de carga excedida. Máximo " + LIMITE_CARGA_AMBIENTAL + " pax por tour.");
        }
        Reserva nueva = new Reserva(generarId(), cliente, fecha, pax, idioma);
        baseDatos.add(nueva);
        return nueva;
    }

    public List<Reserva> obtenerTodas() { return new ArrayList<>(baseDatos); }

    public Reserva buscarPorId(int id) {
        return baseDatos.stream().filter(r -> r.getIdReserva() == id).findFirst().orElse(null);
    }

    public void actualizarReserva(int id, String nuevaFecha, int nuevosPax, String nuevoIdioma) throws Exception {
        Reserva encontrada = buscarPorId(id);
        if (encontrada == null) throw new Exception("Error: El código de reserva no existe.");
        if (nuevosPax > LIMITE_CARGA_AMBIENTAL) throw new Exception("[ALERTA CRÍTICA] Supera el límite de aforo permitido.");

        encontrada.setFecha(nuevaFecha);
        encontrada.setCantidadPersonas(nuevosPax);
        encontrada.setIdiomaGuia(nuevoIdioma);
    }

    public boolean cancelarReserva(int id) {
        Reserva encontrada = buscarPorId(id);
        if (encontrada != null && !encontrada.getEstado().equals("CANCELADA")) {
            encontrada.setEstado("CANCELADA");
            return true;
        }
        return false;
    }
}