package billar_pro.consumo;

import billar_pro.mesa.Mesa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.time.LocalDateTime;

@Repository
public interface ConsumoRepository extends JpaRepository<Consumo, Long>{
    List<Consumo> findByMesaAndSesionIsNull(Mesa mesa);
    List<Consumo> findByFechaBetween(LocalDateTime inicio, LocalDateTime fin);
    List<Consumo> findBySesionFechaAndSesionHoraFinIsNotNull(LocalDate fecha);
    List<Consumo> findBySesionFechaBetweenAndSesionHoraFinIsNotNull(LocalDate inicio,  LocalDate fin);
}


