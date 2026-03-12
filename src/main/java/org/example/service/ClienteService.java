package org.example.service;


import org.example.model.Cliente;
import org.example.model.Fornecedor;
import org.example.repository.ClienteRepository;
import org.example.repository.FornecedorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {





@Autowired
private ClienteRepository clienteRepository;

public Cliente save(Cliente cliente){return clienteRepository.save(cliente);}

public List<Cliente> findAll(){return clienteRepository.findAll();}

}
