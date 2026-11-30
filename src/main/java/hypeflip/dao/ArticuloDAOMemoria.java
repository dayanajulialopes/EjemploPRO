package hypeflip.dao;

import java.util.ArrayList;
import java.util.List;

import hypeflip.model.Articulo;

public class ArticuloDAOMemoria implements ArticuloDAO{

    private final List<Articulo> articulos = new ArrayList<>();

    @Override
    public void añadir(Articulo articulo) {
        this.articulos.add(articulo);
    }

    @Override
    public Articulo buscarPorSKU(String sku) {
        for(Articulo articulo : this.articulos){
            if (articulo.getSku().equalsIgnoreCase(sku)){
                return articulo;
            }
        }
        return null;
    }

    @Override
    public List<Articulo> listarTodos() {
       return new ArrayList<>(this.articulos);
    }

    @Override
    public boolean actualizar(Articulo articulo) {
       for (int i=0; i<this.articulos.size(); i++){
        if(this.articulos.get(i).getSku()
            .equalsIgnoreCase(articulo.getSku())){
                this.articulos.set(i,articulo);
                return true;
            }
       }
       return false;
    }

    @Override
    public boolean eliminar(String sku) {
        for(int i=0;i<this.articulos.size();i++){
            if (this.articulos.get(i).getSku()
                    .equalsIgnoreCase(sku)){
                this.articulos.remove(i);
                return true; 
            }
        }
        return false;
    }
    //dentro de un for de i no se recomienda usar remove
    /*manera para solucionarlo, ocurre lo mismo en ambas, 
    @Override
    public boolean eliminar(String sku) {
        int i;
        for(i=0;i<this.articulos.size();i++){
            if (this.articulos.get(i).getSku()
                    .equalsIgnoreCase(sku)){
              break;  
            }
        }
        if (i < this.articulos.size()){
            this.articulos.remove(i);
            return true;
        }
        return false;
        */
    
    

}