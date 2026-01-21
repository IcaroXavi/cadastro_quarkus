package br.com.cadastro.service;

import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import br.com.cadastro.domain.http.EnderecoHttp;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/")
@RegisterRestClient(configKey = "consulta-cep-api")
public interface EstadoUFHttpService {

    @GET
    @Path("{cep}/json")
    @Produces(MediaType.APPLICATION_JSON)
    EnderecoHttp buscarPorCep(@PathParam("cep") String cep);

}
