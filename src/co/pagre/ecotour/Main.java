package co.pagre.ecotour;

import co.pagre.ecotour.model.Reserva;
import co.pagre.ecotour.service.ReservaService;
import java.util.Scanner;

public class Main {
    private static final ReservaService service = new ReservaService();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion = 0;
        do {
            mostrarMockupDashboard();
            System.out.print(">> Seleccione una opción del menú: ");
            try {
                opcion = Integer.parseInt(scanner.nextLine());
                procesarOrden(opcion);
            } catch (NumberFormatException e) {
                System.out.println("\n[ERROR] Ingrese un número válido.\n");
            }
        } while (opcion != 4);
    }

    // MOCKUP 1: Dashboard
    private static void mostrarMockupDashboard() {
        System.out.println("\n");
        System.out.println("╔═════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║  [ Ecotour App ] - DASHBOARD OPERATIVO (UI-LBL-DisponibilidadCupo)      ║");
        System.out.println("╠═════════════════════════════════════════════════════════════════════════╣");
        System.out.printf("║ %-8s | %-18s | %-10s | %-4s | %-8s | %-8s ║\n", "ID CODE", "CLIENTE", "FECHA", "PAX", "IDIOMA", "ESTADO");
        System.out.println("╟─────────────────────────────────────────────────────────────────────────╢");

        for (Reserva r : service.obtenerTodas()) {
            System.out.printf("║ %-8d | %-18s | %-10s | %-4d | %-8s | %-8s ║\n",
                    r.getIdReserva(), r.getCliente(), r.getFecha(), r.getCantidadPersonas(), r.getIdiomaGuia(), r.getEstado());
        }
        System.out.println("╠═════════════════════════════════════════════════════════════════════════╣");
        System.out.println("║  MENÚ DE ACCIONES:                                                      ║");
        System.out.println("║  [1] + Nueva Reserva    [2] ✎ Editar Reserva    [3] ✖ Anular Reserva    ║");
        System.out.println("║  [4] Salir del Sistema                                                  ║");
        System.out.println("╚═════════════════════════════════════════════════════════════════════════╝");
    }

    private static void procesarOrden(int opcion) {
        switch (opcion) {
            case 1: ejecutarMockupRegistro(); break;
            case 2: ejecutarMockupModificacion(); break;
            case 3: ejecutarMockupCancelacion(); break;
            case 4: System.out.println("Cerrando sesión en PAGRE..."); break;
            default: System.out.println("[AVISO] Opción no válida.");
        }
    }

    // MOCKUP 2: Formulario de Registro (Entrega el ID al final)
    private static void ejecutarMockupRegistro() {
        System.out.println("\n");
        System.out.println("┌─────────────────────────────────────────────────────────┐");
        System.out.println("│  VISTA: FRM-AnadirReserva                               │");
        System.out.println("│  Complete los datos del Turista para asignar su cupo.   │");
        System.out.println("└─────────────────────────────────────────────────────────┘");
        try {
            System.out.print(" 👤 Nombre del Turista: ");
            String cliente = scanner.nextLine();
            System.out.print(" 📅 Fecha (AAAA-MM-DD): ");
            String fecha = scanner.nextLine();
            System.out.print(" 👥 Cantidad de Personas: ");
            int pax = Integer.parseInt(scanner.nextLine());
            System.out.print(" 🗣️  Idioma (Español/Inglés): ");
            String idioma = scanner.nextLine();

            // El servicio genera el ID internamente
            Reserva nuevaReserva = service.registrarReserva(cliente, fecha, pax, idioma);

            // Mockup del VOUCHER GENERADO (Muestra el ID)
            System.out.println("\n╔═════════════════════════════════════════════════════════╗");
            System.out.println("║   ✅ ¡RESERVA CONFIRMADA EXITOSAMENTE!                  ║");
            System.out.println("╟─────────────────────────────────────────────────────────╢");
            System.out.println("║   Su NÚMERO IDENTIFICADOR de reserva es: [ " + nuevaReserva.getIdReserva() + " ]       ║");
            System.out.println("║   Por favor, entregue este número al turista.           ║");
            System.out.println("╚═════════════════════════════════════════════════════════╝\n");

        } catch (Exception e) {
            System.out.println("\n❌ " + e.getMessage() + "\n");
        }
    }

    // MOCKUP 3: Edición
    private static void ejecutarMockupModificacion() {
        System.out.println("\n");
        System.out.println("┌─────────────────────────────────────────────────────────┐");
        System.out.println("│  VISTA: FRM-ModificarReserva                            │");
        System.out.println("│  Ingrese el NÚMERO IDENTIFICADOR para editar.           │");
        System.out.println("└─────────────────────────────────────────────────────────┘");
        try {
            System.out.print(" 🔑 ID de la Reserva: ");
            int id = Integer.parseInt(scanner.nextLine());

            Reserva ref = service.buscarPorId(id);
            if (ref == null) {
                System.out.println(" ❌ La reserva indicada no existe.\n");
                return;
            }

            System.out.print(" 📅 Nueva Fecha (Actual: " + ref.getFecha() + "): ");
            String fecha = scanner.nextLine();
            System.out.print(" 👥 Nuevos Pax (Actual: " + ref.getCantidadPersonas() + "): ");
            int pax = Integer.parseInt(scanner.nextLine());
            System.out.print(" 🗣️  Nuevo Idioma (Actual: " + ref.getIdiomaGuia() + "): ");
            String idioma = scanner.nextLine();

            service.actualizarReserva(id, fecha, pax, idioma);
            System.out.println("\n ✅ Itinerario actualizado con éxito.\n");
        } catch (Exception e) {
            System.out.println("\n ❌ " + e.getMessage() + "\n");
        }
    }

    // MOCKUP 4: Cancelación
    private static void ejecutarMockupCancelacion() {
        System.out.println("\n");
        System.out.println("┌─────────────────────────────────────────────────────────┐");
        System.out.println("│  VISTA: FRM-AnularReserva (Baja Lógica)                 │");
        System.out.println("└─────────────────────────────────────────────────────────┘");
        System.out.print(" 🔑 Ingrese el ID de la reserva a cancelar: ");
        try {
            int id = Integer.parseInt(scanner.nextLine());
            if (service.cancelarReserva(id)) {
                System.out.println("\n ✅ Reserva " + id + " CANCELADA. Cupos de carga liberados.\n");
            } else {
                System.out.println("\n ❌ Operación denegada. ID no existe o ya está cancelada.\n");
            }
        } catch (NumberFormatException e) {
            System.out.println("\n ❌ Formato de ID inválido.\n");
        }
    }
}