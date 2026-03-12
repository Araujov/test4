package org.example.repository;

import org.example.model.Endereco;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.repository.CrudRepository;

public interface EnderecoRepository extends MongoRepository<Endereco, String> {

}

