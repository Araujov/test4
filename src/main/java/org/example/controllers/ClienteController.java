package org.example.controllers;

import org.example.model.Cliente;
import org.example.repository.ClienteRepository;
import org.example.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ClienteController {


    @Autowired
    private ClienteService clienteService;

    @PostMapping("/myproject/api/v1/cliente")
    public Cliente save(Cliente cliente){return clienteService.save(cliente);}

    @GetMapping("/myproject/api/v1/cliente")
    public List<Cliente> findAll(){return clienteService.findAll();}

}
