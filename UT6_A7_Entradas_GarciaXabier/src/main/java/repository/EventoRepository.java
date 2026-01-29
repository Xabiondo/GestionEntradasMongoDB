package repository;

import Model.Evento;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;


@Repository
public interface EventoRepository extends MongoRepository<Evento , String> {

    /***
     * Filtro de stock: eventos con plazasDisponibles > 0.
     * Filtro por categoría y precio: eventos de una categoría que no superen un precio máximo.
     * Búsqueda por fecha: eventos que ocurran a partir de una fecha determinada.
     * Filtro “chollos”: eventos con precioBase entre un mínimo y un máximo.
     * Filtro “últimas plazas”: eventos con plazasDisponibles en un rango (ej: entre 1 y 10).
     */

    @Query("{'plazasDisponibles' : {$gt : 0}}")
    List<Evento> eventosDisponibles();

    @Query("{'categoria' : ?0 , 'precio' : {$lte : ?1}}")
    List<Evento> filtarCategoriaPrecioMaximo(String categoria , double precio);

    @Query("{'fecha' : {$gte : ?0}}")
    List<Evento> eventosSinEmpezar(Date fecha);

    @Query("{'precioBase' : {$gte : ?0 , $lte : ?1}")
    List<Evento> eventosEntrePrecio(double min , double max) ;

    @Query("{'plazasDisponibles' : {$gte : ?0 , $lte : ?1}}")
    List<Evento> eventosConPocasPlazas(int plazasMinimas , int plazasMaximas);


}
