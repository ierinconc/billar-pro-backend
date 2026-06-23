package billar_pro.mesa;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/mesas")
public class MesaController {
    private final MesaService mesaService;

    public MesaController(MesaService mesaService) {
        this.mesaService = mesaService;
    }

    @GetMapping
    public List<Mesa> obtenerTodasLasMesas() {
        return mesaService.obtenerTodasLasMesas();
    }

    @PostMapping
    public Mesa crearMesa(@RequestBody Mesa mesa) {
        return mesaService.crearMesa(mesa);
    }

    @GetMapping("{id}")
    public Mesa obtenerMesaPorId(@PathVariable Long id) {
        return mesaService.obtenerMesaPorId(id);
    }

    @PutMapping("/{id}/ocupar")
    public Mesa ocuparMesa(@PathVariable Long id){
        return mesaService.ocuparMesa(id);
    }

    @PutMapping("/{id}/cerrar")
    public CierreMesaDTO cerrarMesa(@PathVariable Long id){
        return mesaService.cerrarMesa(id);
    }

    @PutMapping("/{id}")
    public Mesa editarMesa(@PathVariable Long id, @RequestBody Mesa datosNuevos) {
        return mesaService.editarMesa(id, datosNuevos);
    }

    @DeleteMapping("/{id}/delete")
    public ResponseEntity<Void> eliminarMesa(@PathVariable Long id) {
        mesaService.eliminarMesa(id);
        return ResponseEntity.noContent().build();
    }





}
