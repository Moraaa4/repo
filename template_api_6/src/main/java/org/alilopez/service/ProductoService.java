package org.alilopez.service;

import org.alilopez.model.Producto;
import org.alilopez.repository.ProductoRepository;

import java.sql.SQLException;
import java.util.List;

public class ProductoService {
    private final ProductoRepository productoRepo;
    public ProductoService(ProductoRepository productoRepo) {
        this.productoRepo = productoRepo;
    }

    public void create(Producto producto) throws SQLException {
        productoRepo.save(producto);
    }

    public List<Producto> getAll() throws SQLException {
        return productoRepo.findAll();
    }
}
