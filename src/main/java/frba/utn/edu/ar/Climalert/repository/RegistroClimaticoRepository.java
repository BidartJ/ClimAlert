package frba.utn.edu.ar.Climalert.repository;

import frba.utn.edu.ar.Climalert.models.RegistroClimatico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RegistroClimaticoRepository extends JpaRepository<RegistroClimatico, Long> {
    Optional<RegistroClimatico> findTopByOrderByFechaConsultaDesc();
}