package br.com.cadastro.service.http;

import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

@Path("/endereco")
@RegisterRestClient(configKey = "consulta-cep-api")
interface EstadoUFHttpService {
  
  @GET
  @Path("{cep}")
  EstadoUF bucarPorCep(String cep);

}
