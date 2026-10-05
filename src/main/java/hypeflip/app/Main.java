package hypeflip.app;

import java.time.LocalDate;

import hypeflip.domain.Articulo;

public class Main {
    public static void main(String[] args) {
        System.out.println("===================================================");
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



    }

}