package org.alilopez.controller;

import io.javalin.http.Context;
import org.alilopez.model.Producto;
import org.alilopez.service.ProductoService;

import java.sql.SQLException;
import java.util.List;

public class ProductoController {
    private final ProductoService productoService;

    public ProductoController(ProductoService productService) {
        this.productoService = productService;
    }

    public void create(Context ctx) {
        try {
            Producto product = ctx.bodyAsClass(Producto.class);

            productoService.create(product);
            ctx.status(201).result("Producto creado");
        } catch (Exception e) {
            ctx.status(400).result("Error al crear producto");
        }
    }

    public void getAll(Context ctx) {
        try {
            List<Producto> products = productoService.getAll();
            ctx.json(products);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            ctx.status(500).result("Error al obtener productos");
        }
    }
}
