package billar_pro.mesa;

import billar_pro.sesion.SesionRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.time.Duration;
import billar_pro.exception.NegocioException;
import billar_pro.sesion.SesionService;
import billar_pro.sesion.Sesion;

@Service
public class MesaService {

    private final SesionService sesionService;
    private final MesaRepository mesaRepository;
    private final SesionRepository sesionRepository;

        public MesaService(MesaRepository mesaRepository, SesionService sesionService, SesionRepository sesionRepository){
            this.mesaRepository = mesaRepository;
            this.sesionService = sesionService;
            this.sesionRepository = sesionRepository;
        }

        public List<Mesa> obtenerTodasLasMesas(){
            return mesaRepository.findAllByActivaTrue();
        }

        public Mesa guardarMesa(Mesa mesa){
            return mesaRepository.save(mesa);
        }

        public Mesa obtenerMesaPorId(Long id){
            return mesaRepository.findById(id)
                    .orElseThrow(()-> new RuntimeException("Mesa no encontrada"));
        }

        public Mesa crearMesa(Mesa mesaNueva) {
            Integer numeroNuevo = mesaNueva.getNumero();

            boolean alreadyExist = mesaRepository.existsByNumeroAndActivaTrue(numeroNuevo);

            if (alreadyExist){
                throw new RuntimeException("Ya existe una mesa activa con ese número");

            }
            if (mesaNueva.getPrecioPorHora() == null){
                throw new RuntimeException("El precio de la hora por mesa es obligatorio");

            }
            if (mesaNueva.getPrecioPorHora() <= 0 ){
                throw new RuntimeException("El precio del tiempo por mesa debe ser mayor a 0");

            }else {
                mesaNueva.setActiva(true);
                mesaNueva.setEstado("LIBRE");

                Mesa mesaGuardada = mesaRepository.save(mesaNueva);
                return mesaGuardada;
            }
        }

        public Mesa editarMesa(Long id, Mesa datosNuevos){

            Mesa mesaExistente = obtenerMesaPorId(id);

            if (mesaExistente == null ){
                throw new RuntimeException("No existe esta mesa");
            }
            if (mesaExistente.getEstado().equals("OCUPADA")){
                throw new RuntimeException("No se puede editar una mesa ocupada");
            }


            mesaExistente.setNumero(datosNuevos.getNumero());
            mesaExistente.setPrecioPorHora(datosNuevos.getPrecioPorHora());

            mesaRepository.save(mesaExistente);

            return mesaExistente;
        }


        public Mesa ocuparMesa(Long id){
            Mesa mesa = obtenerMesaPorId(id);
            if (mesa.getEstado().equals("OCUPADA")){
                throw new NegocioException("La mesa ya está ocupada");
            }
            mesa.setEstado("OCUPADA");
            mesa.setHoraInicio(LocalDateTime.now());
            return mesaRepository.save(mesa);
        }

        public CierreMesaDTO cerrarMesa(Long id){
            Mesa mesa = obtenerMesaPorId(id);

            if (mesa.getEstado().equals("LIBRE")) {
                throw new NegocioException("La mesa ya está libre");
            }
            LocalDateTime ahora = LocalDateTime.now();
            double horas = Duration.between(mesa.getHoraInicio(), ahora).toMinutes() / 60.0;
            double total = horas * mesa.getPrecioPorHora();
            Sesion sesion = sesionService.guardarSesion(mesa, mesa.getHoraInicio(), ahora);

            CierreMesaDTO resultado = new CierreMesaDTO();
            resultado.setHorasJugadas(horas);
            resultado.setPrecioPorHora(mesa.getPrecioPorHora());
            resultado.setTotalAPagar(total);
            resultado.setTotalConsumos(sesion.getTotalConsumos());
            resultado.setTotalGeneral(sesion.getTotalGeneral());

            mesa.setEstado("LIBRE");
            mesa.setHoraInicio(null);
            mesaRepository.save(mesa);
            return resultado;
        }

        public void eliminarMesa(Long id){

            Mesa mesaExistente = obtenerMesaPorId(id);

            if(mesaExistente == null){
                throw new RuntimeException("Mesa no encontrada");
            }

            Boolean tieneSesiones = sesionRepository.existsByMesaId(id);

            if (!tieneSesiones){
                mesaRepository.deleteById(id);
                return;
            }

            if (tieneSesiones){
                mesaExistente.setActiva(false);
                mesaRepository.save(mesaExistente);
                return;
            }
        }

        /*
        FUNCIÓN eliminarMesa(idMesa)

            mesaExistente = buscar mesa por id

            si mesaExistente no existe:
                lanzar error "Mesa no encontrada"

            tieneSesiones = preguntar al repository de sesiones:
                ¿existe alguna sesión con esta mesa?

            si tieneSesiones es false:
                borrar mesa de verdad
                terminar

            si tieneSesiones es true:
                mesaExistente.activa = false
                guardar mesaExistente
                terminar

        FIN
         */

}

