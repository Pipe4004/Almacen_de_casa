package com.house.inventario.service;

import com.house.inventario.model.Producto;
import com.house.inventario.repository.Productorepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 ** @Service indica que esta clase contiene la lógica de negocio.
 */

@Service
public class Productoservice {

        // Se declara el repositorio para poder usar las funciones de la base de datos.
        private final Productorepository productorepository;

        // contruictor para inyectar la dependica del repositiro
        public Productoservice(Productorepository productorepository){
            this.productorepository = productorepository;
        }

    /**
     * CREATE (Crear): Guarda un nuevo libro en la base de datos.
     */
    public Producto guardarProducto(Producto producto){
        //el metodo save() es provisto automaticamente por JpaRepository
        return productorepository.save(producto);
    }

    /**
     * READ (Leer todos): Obtiene una lista con todos los libros guardados.
     */
    public List<Producto>obtenerTodos(){
        // el metodo findAll() trae todos los registros de la tabla
        return productorepository.findAll();
    }
    
    /**
     * READ (Leer por ID): Busca un libro específico usando su identificador.
     * Devuelve un Optional porque el libro podría no existir.
     */

    public Optional<Producto>obtenerPorId(Long id){
        return productorepository.findById(id);
    }
    /**
     * UPDATE (Actualizar): Reemplaza los datos de un libro existente.
     */

    public Producto actualizaProducto(Long id, Producto detallesProducto){
        //primero verificamos si el libro eexiste en la base de datos 
        Optional<Producto> productoExistente = productorepository.findById(id);
        
        if(productoExistente.isPresent()){
            //obtenemos el producto real de la base de datos 
            Producto productoAActualizar = productoExistente.get();
            //actualizamos sus datos con los nuevos datos recibidos 
            productoAActualizar.setNombre(detallesProducto.getNombre());
            productoAActualizar.setMarca(detallesProducto.getMarca());
            productoAActualizar.setCantidad(detallesProducto.getCantidad());
            //guardamos los cambios
            return productorepository.save(productoAActualizar);
        } else{
            //si no existe, retornamos nulo o pordiamos lanzar un error
            return null;
        }
    }

    /**
     * DELETE (Eliminar): Borra un libro de la base de datos usando su ID.
     */
    
    public boolean eliminarProducto(Long id){
        if (productorepository.existsById(id)){
            productorepository.deleteById(id);
            return true;
        }
        return false;
    }



}
