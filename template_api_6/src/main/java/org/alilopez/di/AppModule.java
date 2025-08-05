package org.alilopez.di;

import org.alilopez.controller.ProductoController;
import org.alilopez.repository.ProductoRepository;
import org.alilopez.routes.ProductoRoutes;
import org.alilopez.service.ProductoService;

public class AppModule {
    public static ProductoRoutes initProductos() {
        ProductoRepository productRepo = new ProductoRepository();
        ProductoService productService = new ProductoService(productRepo);
        ProductoController productController = new ProductoController(productService);
        return new ProductoRoutes(productController);
    }

    public static ProductoRoutes initProducts() {
        ProductoRepository productoRepository = new ProductoRepository();
        ProductoService productoService = new ProductoService(productoRepository);
        ProductoController productoController = new ProductoController(productoService);
        ProductoRoutes productoRoutes = new ProductoRoutes(productoController);
        return productoRoutes;
    }
}
