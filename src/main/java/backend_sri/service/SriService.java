package backend_sri.service; // Asegúrate de que el paquete coincida con tu estructura

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.databind.ObjectMapper;
import backend_sri.dto.ContribuyenteDTO;
import backend_sri.dto.RespuestaContribuyenteDTO;
import backend_sri.dto.VehiculoDTO;
import backend_sri.dto.RespuestaVehiculoDTO;
import com.fasterxml.jackson.databind.ObjectMapper;

import backend_sri.dto.*;

import java.util.Arrays;
import java.util.List;



@Service
public class SriService {

    // Inyección de dependencias
    private final RedisService redisService;

    public SriService(RedisService redisService) {
        this.redisService = redisService;
    }

    // --- MÉTODOS DE CACHÉ (PASO 94) ---
    public PuntosLicenciaDTO consultarPuntosLicencia(String cedula) {
        String clave = "ANT:" + cedula;

        // 1. ¿Está en Redis?
        if(redisService.existe(clave)){
            System.out.println("DATOS OBTENIDOS DESDE REDIS");
            String puntosGuardados = redisService.obtener(clave);

            PuntosLicenciaDTO dto = new PuntosLicenciaDTO();
            dto.setCedula(cedula);
            dto.setPuntos(Integer.parseInt(puntosGuardados));
            return dto;
        }

        // 2. Si no, simulamos consulta a la ANT
        System.out.println("CONSULTANDO ANT...");
        Integer puntos = 30; // Valor simulado
        // Simulación temporal debido a la baja disponibilidad
        // del servicio ANT proporcionado en la consigna.
        
        // 3. Guardamos en Redis para la próxima vez
        redisService.guardar(clave, puntos.toString());

        PuntosLicenciaDTO dto = new PuntosLicenciaDTO();
        dto.setCedula(cedula);
        dto.setPuntos(puntos);
        return dto;
    }

    public String existeRuc(String ruc){
        String url = "https://srienlinea.sri.gob.ec/sri-catastro-sujeto-servicio-internet/rest/ConsolidadoContribuyente/existePorNumeroRuc?numeroRuc=" + ruc;
        RestTemplate restTemplate = new RestTemplate();
        return restTemplate.getForObject(url, String.class);
    }

    public String obtenerContribuyente(String ruc){
        String url = "https://srienlinea.sri.gob.ec/sri-catastro-sujeto-servicio-internet/rest/ConsolidadoContribuyente/obtenerPorNumerosRuc?&ruc=" + ruc;
        RestTemplate restTemplate = new RestTemplate();
        return restTemplate.getForObject(url, String.class);
    }
    public RespuestaContribuyenteDTO validarPersonaNatural(String ruc) {

        try {
            String json = obtenerContribuyente(ruc);

            // Protección: Si el SRI no devuelve nada, evitamos el error 500
            if (json == null || json.isEmpty()) {
                RespuestaContribuyenteDTO errorRespuesta = new RespuestaContribuyenteDTO();
                errorRespuesta.setValido(false);
                errorRespuesta.setMensaje("No se pudo obtener información del SRI (respuesta vacía)");
                return errorRespuesta;
            }

            ObjectMapper mapper = new ObjectMapper();

            // Convertimos el JSON limpio a la lista de DTOs
            List<ContribuyenteDTO> lista =
                    Arrays.asList(
                            mapper.readValue(
                                    json,
                                    ContribuyenteDTO[].class
                            )
                    );

            RespuestaContribuyenteDTO respuesta =
                    new RespuestaContribuyenteDTO();

            if(lista.isEmpty()){
                respuesta.setValido(false);
                respuesta.setMensaje("No existe contribuyente");
                return respuesta;
            }

            ContribuyenteDTO contribuyente =
                    lista.get(0);

            // Validación de tipo de contribuyente
            if(!contribuyente.getTipoContribuyente()
                    .equalsIgnoreCase("PERSONA NATURAL")){
                respuesta.setValido(false);
                respuesta.setMensaje(
                        "El RUC no pertenece a una persona natural"
                );
                return respuesta;
            }

            respuesta.setValido(true);
            respuesta.setMensaje("Persona natural válida");
            respuesta.setRazonSocial(contribuyente.getRazonSocial());
            respuesta.setEstado(contribuyente.getEstadoContribuyenteRuc());

            return respuesta;

        }
        catch(Exception e){
            // Si ocurre otro error inesperado, lo lanzamos para verlo en logs
            throw new RuntimeException(e);
        }
    }

    public String obtenerVehiculo(String placa){

        String url =
                "https://srienlinea.sri.gob.ec/sri-matriculacion-vehicular-recaudacion-servicio-internet/rest/BaseVehiculo/obtenerPorNumeroPlacaOPorNumeroCampvOPorNumeroCpn?numeroPlacaCampvCpn="
                        + placa;

        RestTemplate restTemplate = new RestTemplate();

        return restTemplate.getForObject(url, String.class);

    }

    public RespuestaVehiculoDTO consultarVehiculo(String placa){

        try {

            String json = obtenerVehiculo(placa);

            //System.out.println("JSON VEHICULO:");
            //System.out.println(json);

            if(json == null || json.trim().isEmpty()){

                RespuestaVehiculoDTO respuesta =
                        new RespuestaVehiculoDTO();

                respuesta.setEncontrado(false);

                return respuesta;
            }

            ObjectMapper mapper =
                    new ObjectMapper();

            VehiculoDTO vehiculo =
                    mapper.readValue(
                            json,
                            VehiculoDTO.class
                    );
            //System.out.println("PLACA DTO: " + vehiculo.getNumeroPlaca());
            //System.out.println("MARCA DTO: " + vehiculo.getDescripcionMarca());
            //System.out.println("MODELO DTO: " + vehiculo.getDescripcionModelo());

            RespuestaVehiculoDTO respuesta =
                    new RespuestaVehiculoDTO();

            respuesta.setEncontrado(true);

            respuesta.setPlaca(
                    vehiculo.getNumeroPlaca()
            );

            respuesta.setMarca(
                    vehiculo.getDescripcionMarca()
            );

            respuesta.setModelo(
                    vehiculo.getDescripcionModelo()
            );

            respuesta.setAnio(
                    vehiculo.getAnioAuto()
            );

            respuesta.setUltimoPago(
                    vehiculo.getUltimoAnioPagado()
            );

            return respuesta;

        }
        catch(Exception e){

            throw new RuntimeException(e);

        }
    }
}