package com.app.mq.service;

import com.app.mq.domain.Client;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IClienteService  {

    List<Client> getAllClients();
    Client saveClient(Client client);
    Client findClientById(Long id);
    Client updateClient(Long id, Client client);
    void deleteClientById(Long id);
}
