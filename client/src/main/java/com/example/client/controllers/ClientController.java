package com.example.client.controllers;

import com.example.client.entities.Client;
import com.example.client.services.ClientService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Contrôleur REST pour la gestion des clients (Consul Client).
 */
@RestController
@RequestMapping("api/client")
public class ClientController {

    private static final Logger journal = LoggerFactory.getLogger(ClientController.class);

    @Autowired
    private ClientService service;

    @GetMapping
    public List<Client> findAll() {
        journal.info("Liste des clients demandée");
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Client findById(@PathVariable Long id) throws Exception {
        journal.info("Recherche client ID: {}", id);
        return service.findById(id);
    }

    @PostMapping
    public void save(@RequestBody Client client) {
        journal.info("Enregistrement nouveau client: {}", client.getFullName());
        service.addClient(client);
    }
}