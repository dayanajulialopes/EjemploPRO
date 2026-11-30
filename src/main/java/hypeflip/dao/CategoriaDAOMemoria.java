package hypeflip.dao;

import java.util.ArrayList;
import java.util.List;

import hypeflip.model.Categoria;

public class CategoriaDAOMemoria implements CategoriaDAO {
    // un throw si se puede, lo que no se puede es un sout
    private final List<Categoria> categorias = new ArrayList<>();

    @Override
    public void añadir(Categoria categoria) {
        categorias.add(categoria);
    }

    @Override
    public Categoria buscarPorId(int id) {
        int i;
        for (i = 0; i < this.categorias.size(); i++) {
            if (this.categorias.get(i).getId() == id) {
                break;
            }
        }
        if (i == this.categorias.size()) {
            // NO encontrado
            return null;
        } else {
            return this.categorias.get(i);
        }
        /*
         * OTRA MANERA DE HACERLO
         * return this.categorias.get(i);
         * for (Categoria categoria : this.categorias){
         * if (categoria.getId() == id){
         * return categoria;
         * }
         * }
         * return null;
         */
    }

    @Override
    public List<Categoria> listarTodas() {
        return new ArrayList<>(this.categorias);
    }

}
