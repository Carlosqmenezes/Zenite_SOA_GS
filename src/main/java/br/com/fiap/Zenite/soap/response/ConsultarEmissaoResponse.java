package br.com.fiap.Zenite.soap.response;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(
        name = "consultarEmissaoResponse",
        namespace = "http://fiap.com/zenite/emissoes"
)
@XmlAccessorType(XmlAccessType.FIELD)
public class ConsultarEmissaoResponse {

    private String poluente;
    private Double concentracao;

    public String getPoluente() {
        return poluente;
    }

    public void setPoluente(String poluente) {
        this.poluente = poluente;
    }

    public Double getConcentracao() {
        return concentracao;
    }

    public void setConcentracao(Double concentracao) {
        this.concentracao = concentracao;
    }
}