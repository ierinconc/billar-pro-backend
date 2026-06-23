package billar_pro.mesa;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MesaRepository extends JpaRepository<Mesa, Long>{
    List<Mesa> findAllByActivaTrue();

    boolean existsByNumeroAndActivaTrue(Integer numero);

}
