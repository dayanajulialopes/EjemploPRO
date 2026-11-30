package hypeflip.dao;
import java.util.List;
import hypeflip.model.Venta;

public interface VentaDAO {
    void insertar (Venta venta);
    List<Venta> listarTodas();
}
