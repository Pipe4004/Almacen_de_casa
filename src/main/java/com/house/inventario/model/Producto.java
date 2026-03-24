
package com.house.inventario.model;

import com.fasterxml.jackson.annotation.JsonPropertyOrder; /*para darle un orden a los datos*/

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;


/**
 * La anotación @Entity le dice a Spring que esta clase se convertirá en una tabla en la base de datos.
 * La anotación @Data es de Lombok y genera automáticamente los métodos getter, setter y constructores.
 */

@Data
@Entity
@JsonPropertyOrder({"id","nombre","marca","cantidad"})
public class Producto {  
    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    private Long id;
    //Columnas normales de la tabla 
    private String nombre;
    private String marca;
    private String cantidad;
}
