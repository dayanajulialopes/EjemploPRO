package hypeflip.controller;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import hypeflip.dao.ArticuloDAO;
import hypeflip.dao.CategoriaDAO;
import hypeflip.dao.VentaDAO;
import hypeflip.model.Articulo;
import hypeflip.model.Categoria;
import hypeflip.model.EstadoArticulo;
import hypeflip.model.Venta;

public class TiendaController {
    // Necesitamos acceso a los DAOs
    private final ArticuloDAO articuloDAO;
    private final CategoriaDAO categoriaDAO;
    private final VentaDAO ventaDAO;

    public TiendaController(ArticuloDAO articuloDAO, CategoriaDAO categoriaDAO, VentaDAO ventaDAO) {
        this.articuloDAO = articuloDAO;
        this.categoriaDAO = categoriaDAO;
        this.ventaDAO = ventaDAO;
    }

    public boolean registrarCategoria(int id, String nombre){
        // Si el nombre no existe --> no hacemos la operación
        if (nombre == null || nombre.isBlank()){
            return false;
        }
        // Si la categoría existe --> no hademos la operacion
        if (categoriaDAO.buscarPorId(id) != null){
            return false;
        }
        Categoria nueva = new Categoria(id, nombre);
        categoriaDAO.añadir(nueva);
        return true;
    }

    public List<Categoria> listaCategorias(){
        return categoriaDAO.listarTodas();
    }

    public boolean registrarArticulo(String sku, String nombre, String marca,
                                     double precioAdquisicion, int idCategoria,
                                     LocalDate fechaAdquisicion){
        if (sku == null || sku.isBlank() || nombre == null || nombre.isBlank()
            || marca == null || marca.isBlank()){
                return false;
        }
        if (precioAdquisicion < 0 || fechaAdquisicion == null ||
            fechaAdquisicion.isAfter(LocalDate.now())
            ){
                return false;
        }
        Categoria categoria = categoriaDAO.buscarPorId(idCategoria);
        if (categoria == null){
            return false;
        }
        Articulo nuevo = new Articulo(
            sku, 
            nombre,
            marca, 
            precioAdquisicion, 
            fechaAdquisicion, 
            EstadoArticulo.STOCK, 
            categoria);
        articuloDAO.añadir(nuevo);
        return true;
    }

    public boolean registrarArticulo(String sku, String nombre, String marca,
                                     double precioAdquisicion, int idCategoria){
        return registrarArticulo(sku, nombre, marca, precioAdquisicion, idCategoria, LocalDate.now());
    }
    //Sobrecarga de métodos, sirve para cuándo vende en el mismo día. (Lo de arriba)

    public List<Articulo> listarArticulos(){
        return articuloDAO.listarTodos();
    }

    public List<Articulo> listarArticulosEnStock(){
        List<Articulo> articulosEnStock = new ArrayList<>();
        for(Articulo articulo : articuloDAO.listarTodos()){
            if (articulo.getEstado() == EstadoArticulo.STOCK){
                articulosEnStock.add(articulo);
            }
        }
        return articulosEnStock;
            }

    public boolean eliminarArticulo (String sku){
        return articuloDAO.eliminar(sku);
    }
    //Los métodos van en el controller 

     public boolean venderArticulo(String sku, double precioVenta, LocalDate fechaVenta){
        Articulo articulo = articuloDAO.buscarPorSKU(sku);
        if (articulo == null || articulo.getEstado() == EstadoArticulo.SOLD){
            return false;
        }
        if (precioVenta <= 0){
            return false;
        }
        if(fechaVenta == null || fechaVenta.isAfter(LocalDate.now()) || fechaVenta.isBefore(articulo.getFechaAdquisicion())){
            return false;
        }
        articulo.setEstado(EstadoArticulo.SOLD);
        articuloDAO.actualizar(articulo);
        //Si no se coloca el actualizar, es como si no se hubiese hecho nada pq no se guarda en la base de datos.

        //Calcular el nuevo id
        // Funciona solo si no elimino filas intermedias = int id = ventaDAO.listarTodas().size() +1
        int id = ventaDAO.listarTodas().getLast().getId() + 1;

        Venta nueva = new Venta(0, articulo, precioVenta, fechaVenta);
        ventaDAO.insertar(nueva);
        return true;
    }

     public List<Venta> listarVentas(){
        return ventaDAO.listarTodas();
    }

    public double calcularBeneficioTotal(){
        double beneficioTotal = 0.0;
        for(Venta venta : ventaDAO.listarTodas()){
            beneficioTotal += venta.getPrecioVenta() - venta.getBeneficio();
        }
        return beneficioTotal;
    }
}