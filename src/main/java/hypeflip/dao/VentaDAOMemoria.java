package hypeflip.dao;

import java.util.ArrayList;
import java.util.List;

import hypeflip.model.Venta;

public class VentaDAOMemoria implements VentaDAO{
    private final List<Venta> ventas= new ArrayList<>();
    @Override
    public void insertar(Venta venta) {
        ventas.add(venta);
    }

    @Override
    public List<Venta> listarTodas() {
        return new ArrayList<>(ventas);
    }

}