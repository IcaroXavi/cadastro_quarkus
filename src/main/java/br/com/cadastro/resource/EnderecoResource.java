package br.com.cadastro.resource;

import br.com.cadastro.domain.http.EnderecoHttp;
import br.com.cadastro.service.EstadoUFHttpService;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.rest.client.inject.RestClient;

@Path("/endereco")
public class EnderecoResource {

    @Inject
    @RestClient
    EstadoUFHttpService estadoUFHttpService;

    @GET
    @Path("/{cep}")
    @Produces(MediaType.APPLICATION_JSON)
    public EnderecoHttp buscarPorCep(@PathParam("cep") String cep) {
        return estadoUFHttpService.buscarPorCep(cep);
    }
}
