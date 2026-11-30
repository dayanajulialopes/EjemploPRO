package hypeflip.model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Venta {
    private final int id; //final es solo si NO se modifica
    private final Articulo articulo;
    private final double precioVenta;
    private final LocalDate fechaVenta;

    public Venta(int id, Articulo articulo, double precioVenta, LocalDate fechaVenta) {
        this.id = id;
        this.articulo = articulo;
        this.precioVenta = precioVenta;
        this.fechaVenta = fechaVenta;
    }

    public int getId() {
        return id;
    }

    public Articulo getArticulo() {
        return articulo;
    }

    public double getPrecioVenta() {
        return precioVenta;
    }

    public LocalDate getFechaVenta() {
        return fechaVenta;
    }

    public double getBeneficio(){
        return this.precioVenta - this.articulo.getPrecioAdquisicion();
    }

    public long getDiasEnStock(){
        //te calcula 3 semanas más -> this.fechaVenta.plus(3, ChronoUnit.WEEKS);
        return ChronoUnit.DAYS.between(articulo.getFechaAdquisicion(), this.fechaVenta);
        //otra manera de hacer lo mismo, dan el mismo resultado.
        //return this.articulo.getFechaAdquisicion().until(this.fechaVenta, ChronoUnit.DAYS);
    }


    @Override
    public String toString() {
        return String.format("Venta %d | %s | %.2f € | %s", id, articulo.getSku(), precioVenta, fechaVenta);
    }
}
