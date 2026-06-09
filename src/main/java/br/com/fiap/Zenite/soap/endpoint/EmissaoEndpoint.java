package br.com.fiap.Zenite.soap.endpoint;

import br.com.fiap.Zenite.soap.request.*;
import br.com.fiap.Zenite.soap.response.*;

import org.springframework.ws.server.endpoint.annotation.*;

@Endpoint
public class EmissaoEndpoint {

    private static final String NAMESPACE_URI =
            "http://fiap.com/zenite/emissoes";

    @PayloadRoot(
            namespace = NAMESPACE_URI,
            localPart = "consultarEmissaoRequest"
    )
    @ResponsePayload
    public ConsultarEmissaoResponse consultarEmissao(
            @RequestPayload ConsultarEmissaoRequest request) {

        ConsultarEmissaoResponse response =
                new ConsultarEmissaoResponse();

        response.setPoluente("CO2");
        response.setConcentracao(45.8);

        return response;
    }

    @PayloadRoot(
            namespace = NAMESPACE_URI,
            localPart = "registrarEmissaoRequest"
    )
    @ResponsePayload
    public RegistrarEmissaoResponse registrarEmissao(
            @RequestPayload RegistrarEmissaoRequest request) {

        RegistrarEmissaoResponse response =
                new RegistrarEmissaoResponse();

        response.setMensagem(
                "Poluente registrado: "
                        + request.getPoluente());

        return response;
    }
}