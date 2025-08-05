package org.alilopez.routes;

import io.javalin.Javalin;
import org.alilopez.controller.ProductoController;

public class ProductoRoutes {
    private final ProductoController productoController;
    public ProductoRoutes(ProductoController productoController) {
        this.productoController = productoController;
    }
    public void register(Javalin app) {
        app.get("/productos", productoController::getAll);
        app.post("/productos", productoController::create);
        //app.get("/products/{id}", productController::getById);
        // app.put("/products/:id", productController::update);
        // app.delete("/products/:id", productController::delete);
    }
}
