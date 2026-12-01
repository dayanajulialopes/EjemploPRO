package hypeflip.view;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.Scanner;

import javax.swing.plaf.synth.SynthStyle;

import hypeflip.controller.TiendaController;
import hypeflip.model.Articulo;
import hypeflip.model.Categoria;
import hypeflip.model.Venta;

public class VistaConsola {
    private final TiendaController controlador;

    private final Scanner scanner;

    public VistaConsola(TiendaController controlador, Scanner scanner) {
        this.controlador = controlador;
        this.scanner = scanner;
    }

    // Métodos auxiliares para leer de manera segura
    private String leerTexto(String mensaje){
        String texto;
        do {
            System.out.print(mensaje);
            texto = scanner.nextLine().trim();
        } while (texto.isEmpty());
        return texto;
    }

    private int leerEntero(String mensaje){
        System.out.print(mensaje);
        while (!scanner.hasNextInt()){
            System.out.print("Debe ser un numero entero. " + mensaje);
            scanner.nextLine();
        }
        int valor = scanner.nextInt();
        scanner.nextLine();
        return valor;
    }

    private double leerDecimal(String mensaje){
        System.out.print(mensaje);
        while (!scanner.hasNextDouble()){
            System.out.print("Debe ser un valor con decimales. " + mensaje);
            scanner.nextLine();
        }
        double valor = scanner.nextDouble();
        scanner.nextLine();
        return valor;
    }

    public void iniciar(){
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Opción [1-3, 0 para finalizar] : ");
            switch (opcion) {
                case 1 -> listarCategorias();
                case 2 -> registrarArticulo();
                case 3 -> listarArticulos();
                case 4 -> venderArticulo();
                case 5 -> verVentas();
                case 0 -> System.out.println("Cerrando HypeFlip. Hasta la vista!");
                default -> System.out.println("Opción no válida");
            }
        } while (opcion != 0);
    }

    private void verVentas() {
        List<Venta> ventas = controlador.listarVentas();
        if (ventas.isEmpty()){
            System.out.println("\nNo hay ninguna venta en la base de datos\n");
        } else {
            System.out.print(
                """

                ------ Listado de Ventas ------

                %-4s %-12s %-12s %10s %10s %6s
                """.formatted( "ID", "FECHA", "SKU", "VENTA", "BENEFICIO", "DÍAS")
            );
            for(Venta venta : ventas){
                System.out.println(
                    "%-4d %-12s %-12s %9.2f€ %9.2f€ %6d%n".formatted(
                        venta.getId(),
                        venta.getFechaVenta(),
                        venta.getArticulo().getSku(),
                        venta.getPrecioVenta(),
                        venta.getBeneficio(),
                        venta.getDiasEnStock()
                    )
                );
            }
        }
        System.out.println();
    }

    private void venderArticulo() {
        List<Articulo> articulos = controlador.listarArticulosEnStock();
        mostrarTablaArticulos(articulos);
        if (articulos.isEmpty()){
            return;
        }
        String sku    = leerTexto("SKU          : ");
        double precio = leerDecimal("Precio Venta : ");
        LocalDate fecha = leerFecha();
        if (controlador.venderArticulo(sku, precio, fecha)){
            System.out.println("\nArtículo vendido con éxito!\n");
        } else {
            System.out.println("""
                ---------------------------------------------------------
                Ha habido un problema al vender el artículo. Revise:

                - No debe existir ningún artículo con ese SKU
                - El precio debe ser MAYOR que 0
                - La fecha no puede ser posterior a la fecha de hoy
                ---------------------------------------------------------

                """);
        }
    }

    private LocalDate leerFecha() {
        System.out.println("¿La fecha es hoy? (s/n)");
        String resp = scanner.nextLine().trim();
        if (resp.equalsIgnoreCase("s")){
            return LocalDate.now();
        }
        int año = leerEntero("Año        :");
        int mes = leerEntero("Mes (1-12) :");
        while (mes < 1 || mes > 12){
            mes = leerEntero("Mes no válido. Mes (1-12) :");
        }
        int diasMes = YearMonth.of(año, mes).lengthOfMonth();
        int diaMes = leerEntero("Día (1-%d) : ".formatted(diasMes));
        while (diaMes < 1 || diaMes > diasMes) {
            diaMes = leerEntero("Día no válido. Día (1-%d) : ".formatted(diasMes));
        }
        return LocalDate.of(año, mes, diaMes);
    }

    private void listarArticulos() {
        List<Articulo> articulos = controlador.listarArticulos();
        mostrarTablaArticulos(articulos);
    }

    private void mostrarTablaArticulos(List<Articulo> articulos) {
        if (articulos.isEmpty()){
            System.out.println("Todavía no hay registrado ningún artículo");
        } else {
            System.out.print(
            """
            ---- Listado de Artículos ----
            %-14s%-30s%-15s%-15s%-10s%-15s%-10s
            """.formatted(
                "SKU",
                "NOMBRE",
                "MARCA",
                "CATEGORÍA",
                "PRECIO",
                "FECHA",
                "ESTADO"
            ));
            for(Articulo articulo:articulos){
                System.out.println(
                    "%-14s%-30s%-15s%-15s%6.2f    %-15s%-10s".formatted(
                        articulo.getSku(),
                        articulo.getNombre(),
                        articulo.getMarca(),
                        articulo.getCategoria().getNombre(),
                        articulo.getPrecioAdquisicion(),
                        articulo.getFechaAdquisicion(),
                        articulo.getEstado()
                    )
                );
            }
        }
        System.out.println();
    }

    private void registrarArticulo() {
        System.out.println("\n---- NUEVO ARTÍCULO ----");
        String sku      = leerTexto("SKU                    : ");
        String nombre   = leerTexto("Nombre                 : ");
        String marca    = leerTexto("Marca                  : ");
        double precio   = leerDecimal("Precio de Adquisición :");
        listarCategorias();
        int idCategoria = leerEntero("ID de la categoría      :");
        if (controlador.registrarArticulo(sku, nombre, marca, precio, idCategoria)){
            System.out.println("\nArtículo registrado correctamente");
        } else {
            System.out.println("""
                ---------------------------------------------------------
                Ha habido un problema al registrar el artículo. Revise:

                - No debe existir ningún artículo con ese SKU
                - El precio debe ser MAYOR que 0
                - Debe existir una categoría con el ID indicado
                ---------------------------------------------------------

                """);
        }
    }

    private void listarCategorias() {
        List<Categoria> categorias = controlador.listaCategorias();
        // Mostrar los datos en una tabla
        if (categorias.isEmpty()){
            System.out.println("Todavía no hay ninguna categoria.");
        } else {
            System.out.print("""

                ----  Listado de Categorias ----
                %-5s%-30s
                """.formatted("ID","NOMBRE"));
            for(Categoria categoria : categorias){
                System.out.println("%3d  %-30s".formatted(categoria.getId(), categoria.getNombre()));
            }
        }
        System.out.println();
    }

    private void mostrarMenu(){
        System.out.print(
            """
            =========== HypeFlip 2.0 ========
            1. Ver Categorías
            2. Registrar Artículo
            3. Ver Inventario
            4. Vender Artículo
            5. Ver Ventas y Beneficio
            0. Salir
            
            """
        );
    }

    public static void main(String[] args) {
        VistaConsola vc = new VistaConsola(null, new Scanner(System.in));
        vc.iniciar();
    }
    
}
