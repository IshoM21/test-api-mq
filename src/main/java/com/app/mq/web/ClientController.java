package com.app.mq.web;

import com.app.mq.domain.Client;
import com.app.mq.service.IClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/client")
public class ClientController {

    @Autowired
    IClienteService clienteService;

    @GetMapping("/all")
    public ResponseEntity<?> getAllClients(){
        List<Client> list = clienteService.getAllClients();
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping
    public String testClient(){
        return "testClient";
    }


    @PostMapping("/add")
    public ResponseEntity<?> addClient(@RequestBody Client client){
        Client newClient = clienteService.saveClient(client);
        return ResponseEntity.status(HttpStatus.CREATED).body(newClient);
    }


}
