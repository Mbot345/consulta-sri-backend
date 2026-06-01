package backend_sri.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class VehiculoDTO {

    private String numeroPlaca;
    private String descripcionMarca;
    private String descripcionModelo;
    private Integer anioAuto;
    private Integer ultimoAnioPagado;

    public String getNumeroPlaca() {
        return numeroPlaca;
    }

    public void setNumeroPlaca(String numeroPlaca) {
        this.numeroPlaca = numeroPlaca;
    }

    public String getDescripcionMarca() {
        return descripcionMarca;
    }

    public void setDescripcionMarca(String descripcionMarca) {
        this.descripcionMarca = descripcionMarca;
    }

    public String getDescripcionModelo() {
        return descripcionModelo;
    }

    public void setDescripcionModelo(String descripcionModelo) {
        this.descripcionModelo = descripcionModelo;
    }

    public Integer getAnioAuto() {
        return anioAuto;
    }

    public void setAnioAuto(Integer anioAuto) {
        this.anioAuto = anioAuto;
    }

    public Integer getUltimoAnioPagado() {
        return ultimoAnioPagado;
    }

    public void setUltimoAnioPagado(Integer ultimoAnioPagado) {
        this.ultimoAnioPagado = ultimoAnioPagado;
    }
}