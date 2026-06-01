package backend_sri.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties; // 1. Agrega este import

@JsonIgnoreProperties(ignoreUnknown = true)
public class ContribuyenteDTO {

    private String numeroRuc;
    private String razonSocial;
    private String tipoContribuyente;
    private String estadoContribuyenteRuc;

    public String getNumeroRuc() {
        return numeroRuc;
    }

    public void setNumeroRuc(String numeroRuc) {
        this.numeroRuc = numeroRuc;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public String getTipoContribuyente() {
        return tipoContribuyente;
    }

    public void setTipoContribuyente(String tipoContribuyente) {
        this.tipoContribuyente = tipoContribuyente;
    }

    public String getEstadoContribuyenteRuc() {
        return estadoContribuyenteRuc;
    }

    public void setEstadoContribuyenteRuc(String estadoContribuyenteRuc) {
        this.estadoContribuyenteRuc = estadoContribuyenteRuc;
    }
}
