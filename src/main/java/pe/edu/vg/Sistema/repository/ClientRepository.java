package pe.edu.vg.Sistema.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pe.edu.vg.Sistema.model.Cliente;

// El repositoria es para acceder a los datos del cliente en la bd
@Repository
public interface ClientRepository extends JpaRepository<Cliente, Long> {


}
