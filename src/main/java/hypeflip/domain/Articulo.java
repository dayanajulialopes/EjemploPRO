package hypeflip.domain;

import java.time.LocalDate;

public class Articulo{
    private String sku;
    private String nombre;
    private String marca;
    private double precioAdquisicion;
    private LocalDate fechaAdquisicion;
    private String estado; //Solo debe admitir los valores de texto: "STOCK" o "SOLD"
    
    public Articulo(String sku, String nombre, String marca, double precioAdquisicion, LocalDate fechaAdquisicion,
            String estado) {
        this.sku = sku;
        this.nombre = nombre;
        this.marca = marca;
        this.precioAdquisicion = precioAdquisicion;
        this.fechaAdquisicion = fechaAdquisicion;
        this.estado = estado;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public double getPrecioAdquisicion() {
        return precioAdquisicion;
    }

    public void setPrecioAdquisicion(double precioAdquisicion) {
        this.precioAdquisicion = precioAdquisicion;
    }

    public LocalDate getFechaAdquisicion() {
        return fechaAdquisicion;
    }

    public void setFechaAdquisicion(LocalDate fechaAdquisicion) {
        if (this.precioAdquisicion <0 ){
            System.err.println("El precio de adquisición NO PUEDE SER NEGATIVO");
        } else {
        this.fechaAdquisicion = fechaAdquisicion;
        }
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "Articulo [sku=" + sku + ", nombre=" + nombre + ", marca=" + marca + ", precioAdquisicion="
                + precioAdquisicion + ", fechaAdquisicion=" + fechaAdquisicion + ", estado=" + estado + "]";
    }
    
    

        

}