package hypeflip.dao;

import java.util.List;

import hypeflip.model.Articulo;

public interface ArticuloDAO {
    void añadir(Articulo articulo);
    Articulo buscarPorSKU(String sku);
    List<Articulo> listarTodos();
    boolean actualizar(Articulo articulo); //Cabe la posibilidad de que no exista, entonces no es void.
    boolean eliminar (String sku);
    
}
