package org.example.repository;

import org.example.model.Fornecedor;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.repository.CrudRepository;

public interface FornecedorRepository  extends MongoRepository<Fornecedor, String> {

}
