package br.com.senac.api.services;

import br.com.senac.api.dtos.ClientesRequestDto;
import br.com.senac.api.entidades.Clientes;
import br.com.senac.api.repositorios.ClientesRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClientesService {

    @Autowired
    private ClientesRepositorio clientesRepositorio;

    public List<Clientes> listar(){
        return clientesRepositorio.findAll();

    }

    public Clientes criar(ClientesRequestDto cliente){

        Clientes clientesSaida = new Clientes();
        clientesSaida.setNome(cliente.getNome());
        clientesSaida.setDocumento(cliente.getDocumento());
        clientesSaida.setEmail(cliente.getEmail());
        clientesSaida.setDataNascimento(cliente.getDataNascimento());

        return clientesRepositorio.save(clientesSaida);
    }

}
