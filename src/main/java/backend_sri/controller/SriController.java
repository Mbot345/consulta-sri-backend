package backend_sri.controller; // Asegúrate que coincida con tu estructura

import backend_sri.service.SriService; // Importa tu nuevo servicio
import backend_sri.service.RedisService; // 1. Importa tu nuevo servicio
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.CrossOrigin;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/sri")
public class SriController {

    private final SriService sriService;
    private final RedisService redisService; // 2. Declara el servicio

    // Inyección de dependencias a través del constructor
    public SriController(SriService sriService, RedisService redisService) {
        this.sriService = sriService;
        this.redisService = redisService;
    }

    @GetMapping("/cache-test")
    public String cacheTest(){
        redisService.guardar("prueba", "Hola Redis");
        return redisService.obtener("prueba");
    }

    @GetMapping("/{ruc}")
    public String consultarRuc(@PathVariable String ruc){
        return sriService.existeRuc(ruc);
    }

    @GetMapping("/datos/{ruc}")
    public String obtenerDatos(@PathVariable String ruc){
        return sriService.obtenerContribuyente(ruc);
    }

    @GetMapping("/validar/{ruc}")
    public Object validarPersonaNatural(
            @PathVariable String ruc){

        return sriService.validarPersonaNatural(ruc);

    }

    @GetMapping("/vehiculo/{placa}")
    public String obtenerVehiculo(
            @PathVariable String placa){

        return sriService.obtenerVehiculo(placa);

    }

    @GetMapping("/vehiculo-info/{placa}")
    public Object obtenerVehiculoInfo(
            @PathVariable String placa){

        return sriService.consultarVehiculo(placa);
    }

    @GetMapping("/ant/{cedula}")
    public Object consultarPuntos(@PathVariable String cedula){
        return sriService.consultarPuntosLicencia(cedula);
    }

}