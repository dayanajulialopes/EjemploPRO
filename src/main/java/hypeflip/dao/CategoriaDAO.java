package hypeflip.dao;

import java.util.List;

import hypeflip.model.Categoria;

public interface CategoriaDAO {
    void añadir(Categoria categoria);
    Categoria buscarPorId(int id);
    //en el dao nunca se muestra mensajes, para almacenar info, List o Matrices
    List<Categoria> listarTodas();
}
