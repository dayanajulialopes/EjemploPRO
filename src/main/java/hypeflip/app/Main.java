package hypeflip.app;

import java.time.LocalDate;
import java.util.Scanner;

import hypeflip.controller.TiendaController;
import hypeflip.dao.ArticuloDAO;
import hypeflip.dao.ArticuloDAOMemoria;
import hypeflip.dao.CategoriaDAO;
import hypeflip.dao.CategoriaDAOMemoria;
import hypeflip.dao.VentaDAO;
import hypeflip.dao.VentaDAOMemoria;
import hypeflip.view.VistaConsola;

public class Main {
    public static void main(String[] args) {
        // 1. MODELO (DAO)
        CategoriaDAO categoriaDAO = new CategoriaDAOMemoria();
        ArticuloDAO articuloDAO = new ArticuloDAOMemoria();
        VentaDAO ventaDAO = new VentaDAOMemoria();

        // 2. CONTROLADOR
        TiendaController controlador = new TiendaController(articuloDAO, categoriaDAO, ventaDAO);

        // 3. VISTA
        VistaConsola vc = new VistaConsola(controlador, new Scanner(System.in));
        cargarDatosDeEjemplo(controlador);
        vc.iniciar();
    }

    private static void cargarDatosDeEjemplo(TiendaController controlador) {
        controlador.registrarCategoria(1, "Zapatillas");
        controlador.registrarCategoria(2, "Ropa");
        controlador.registrarCategoria(3, "Accesorios");

        controlador.registrarArticulo("NK-JO1-RET", "Jordan 1 Retro High Chicago", "Nike",
                180.0, 1, LocalDate.of(2026, 9, 1));
        controlador.registrarArticulo("SP-HOO-BLK", "Supreme Box Logo Hooded", "Supreme",
                220.0, 2, LocalDate.of(2026, 9, 15));
        controlador.registrarArticulo("NE-CAP-NYY", "Gorra 59FIFTY Yankees", "New Era", 25.0, 3);

        controlador.venderArticulo("NK-JO1-RET", 260.0, LocalDate.of(2026, 9, 20));
    }
}




        /*System.out.println("===================================================");
        System.out.println("        INICIANDO VALIDACIÓN DE ENTORNO: HYPEFLIP  ");
        System.out.println("===================================================\n");

        Articulo zapasNike = new Articulo(
                "NK-JO1-RET",
                "Jordan 1 Retro High Chicago",
                "Nike",
                180.00,
                LocalDate.now(),
                "STOCK");

        System.out.println("[SISTEMA] Zapatilla creada y guardada con éxito en la memoria RAM:");
        System.out.println(zapasNike); // zapasNike.toString()
        System.out.println("---------------------------------------------------\n");
        
         System.out.println("[SISTEMA] Intentando actualizar el precio a un valor correcto de 195.00 €...");
        zapasNike.setPrecioAdquisicion(195.00);
        System.out.println("Precio obtenido mediante el getter: " + zapasNike.getPrecioAdquisicion() + " €\n");



    }*/

