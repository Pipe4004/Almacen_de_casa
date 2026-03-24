package com.house.inventario.controller;

import com.house.inventario.model.Producto;
import com.house.inventario.service.Productoservice;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;


/**
 **@RestController indica que esta clase responderá peticiones web y devolverá datos (como JSON), no pantallas HTML.
 * @RequestMapping("/api/libros") define la URL base para todos los métodos de esta clase.
 */

@RestController
@RequestMapping("/api/Productos")
public class Productocontroller {

    private final Productoservice productoservice;

    // Inyeccion de dependencias: el controlador necesita del servicio para funcionar
    public Productocontroller(Productoservice productoservice){
        this.productoservice = productoservice;
    }

    /**
     * CREATE - POST: Se usa para enviar y crear nuevos datos.
     ** @RequestBody indica que los datos del libro vendrán en el cuerpo de la petición (en formato JSON).
     */
    
    @PostMapping
    public Producto crearProducto(@RequestBody Producto producto){
        return productoservice.guardarProducto(producto);
    }
    /**
     * READ ALL - GET: Se usa para solicitar información.
     */
    @GetMapping
    public List<Producto> ListarTodos(){
        return productoservice.obtenerTodos();
    }

    /**
     * READ BY ID - GET: Solicita información de un elemento específico.
     * @PathVariable captura el número que venga en la URL (ejemplo: /api/libros/1 captura el 1).
     * ResponseEntity permite controlar el código de estado HTTP (200 OK, 404 Not Found, etc.).
     */

    @GetMapping("/{id}")
    public ResponseEntity<Producto> obtenerProductoPorId(@PathVariable Long id){
        Optional<Producto> producto = productoservice.obtenerPorId(id);
        if(producto.isPresent()){
            return ResponseEntity.ok(producto.get()); //Retorna HTTP 200 con el libro
        } else{
            return ResponseEntity.notFound().build(); // retorna HTTP 404 si no existe
        }
    }

    /**
     * UPDATE - PUT: Se usa para actualizar un registro completo.
     */
    @PutMapping("/{id}")
    public ResponseEntity<Producto> actualizarProducto(@PathVariable Long id, @RequestBody Producto detallesProducto) {
        Producto ProdcutoActualizado = productoservice.actualizaProducto(id, detallesProducto);
        if (ProdcutoActualizado != null) {
            return ResponseEntity.ok(ProdcutoActualizado); // Retorna HTTP 200 con los nuevos datos
        } else {
            return ResponseEntity.notFound().build(); // Retorna HTTP 404
        }
    }

    /**
     * DELETE - DELETE: Se usa para eliminar un registro.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarProducto(@PathVariable Long id) {
        boolean eliminado = productoservice.eliminarProducto(id);
        if (eliminado) {
            return ResponseEntity.noContent().build(); // Retorna HTTP 204 (Éxito sin contenido)
        } else {
            return ResponseEntity.notFound().build(); // Retorna HTTP 404
        }
    }





    
}
