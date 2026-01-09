package pe.edu.vg.Sistema.rest;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.edu.vg.Sistema.model.Cliente;
import pe.edu.vg.Sistema.service.ClienteService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/clientes")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class ClientRest {

    private final ClienteService clienteService;

    @GetMapping
    public List<Cliente> obtenertodos(){
        return clienteService.obtenertodos();
    }

}
