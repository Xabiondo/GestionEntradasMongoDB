package repository;


import Model.Evento;
import Model.Usuario;
import org.springframework.data.mongodb.MongoTransactionOptionsResolver;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UsuarioRespository  extends MongoRepository<Usuario, String> {



}
