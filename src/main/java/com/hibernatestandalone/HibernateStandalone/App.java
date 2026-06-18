package com.hibernatestandalone.HibernateStandalone;

import com.hibernatestandalone.entity.Producto;
import com.hibernatestandalone.entity.Categoria;
import com.hibernatestandalone.services.ProductoService;
import com.hibernatestandalone.services.CategoriaService;
import java.util.List;

public class App {

    public static void main(String[] args) {
           
        // CREACION DE PRODUCTO NUEVO
//        ProductoService productoService = new ProductoService();
//
//        Producto p = new Producto();
//
//        
//        p.setNombre("Teclado");
//        p.setPrecio(25000);
//        p.setStock(5);
//        
//        productoService.create(p);
//        System.out.println("Producto creado");

          // MOSTRAR TODOS LOS PRODUCTOS CREADOS EN LA BASE DE DATOS
//        ProductoService productoService = new ProductoService();

//        List<Producto> productos = productoService.getAll();
//
//        for(Producto p : productos) {
//            System.out.println(
//                    "ID: " + p.getIdProducto() + "\n"
//                    + "- Nombre: " + p.getNombre() + "\n"
//                    + "-Precio: $" + p.getPrecio() + "\n"
//                    + "- Stock: " + p.getStock());
//        }
//        // BUSCAR UN PRODUCTO POR ID
////        ProductoService productoService = new ProductoService();
//        Producto producto = productoService.findById(1);
//        System.out.println(producto);
//        
//        // MODIFICAR PRODUCTO DE BASE DE DATOS
////        ProductoService productoService = new ProductoService();
////        Producto producto = productoService.findById(1);
//        producto.setStock(10);
//        productoService.update(producto);
//        System.out.println(producto);
//        
//        // ELIMINAR PRODUCTO
////        ProductoService productoService = new ProductoService();
//        productoService.delete(1);
//        System.out.println("Producto eliminado");
//        
//        System.out.println(productoService.getAll() );
//        
//        // CREAR CATEGORIA
        CategoriaService categoriaService = new CategoriaService();
//        Categoria c = new Categoria();
//        c.setNombre("Tecnologia");
//        categoriaService.create(c);
//        System.out.println("Categoria creada");
        // CREAR PRODUCTO CON LA CATEGORIA
//        ProductoService productoService = new ProductoService();
//        Categoria categoria = categoriaService.findById(1);
//        Producto p = new Producto();
//        
//        p.setNombre("Teclado");
//        p.setPrecio(15000);
//        p.setStock(5);
//        p.setCategoria(categoria);
//        productoService.create(p);

        // VER PRODUCTOS POR CATEGORIA
//        Categoria categoria = categoriaService.findById(1);
//
//        System.out.println(categoria);
//
//        System.out.println(categoria.getProductos());
    }
}