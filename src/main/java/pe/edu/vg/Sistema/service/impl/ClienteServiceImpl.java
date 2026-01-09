package pe.edu.vg.Sistema.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import pe.edu.vg.Sistema.model.Cliente;
import pe.edu.vg.Sistema.repository.ClientRepository;
import pe.edu.vg.Sistema.service.ClienteService;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ClienteServiceImpl implements ClienteService {

    private final ClientRepository clientRepository;

    // Listar Todos
    @Override
    public List<Cliente> obtenertodos() {
        log.info("Se obtuvieron todos los clientes.");
        return clientRepository.findAll();
    }

}
