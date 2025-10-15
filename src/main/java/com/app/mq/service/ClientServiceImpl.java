package com.app.mq.service;

import com.app.mq.domain.Client;
import com.app.mq.repository.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClientServiceImpl implements IClienteService {

    @Autowired
    private ClientRepository clientRepository;


    @Override
    public List<Client> getAllClients() {
        return clientRepository.findAll();
    }

    @Override
    public Client saveClient(Client client) {
        if(clientRepository.existsByRfc(client.getRfc())) {
            throw new RuntimeException("El RFC ya existe en el sistema");
        }
        return clientRepository.save(client);
    }

    @Override
    public Client findClientById(Long id) {
        return clientRepository.findById(id).orElseThrow( () -> new RuntimeException("Cliente no encontrado") );
    }

    @Override
    public Client updateClient(Long id, Client client) {
        if(!clientRepository.existsById(id)) {
            throw new RuntimeException("Cliente no existe");
        }
        client.setId(id);
        return clientRepository.save(client);
    }

    @Override
    public void deleteClientById(Long id) {
        clientRepository.deleteById(id);
    }
}
