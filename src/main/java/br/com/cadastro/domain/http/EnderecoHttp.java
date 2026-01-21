package br.com.cadastro.domain.http;

public class EnderecoHttp {
  private String logradouro;
  private String bairro;
  private String localidade;
  private String estado;
  private EstadoUF estadoUF;

  public String getLogradouro() {
    return logradouro;  
  }

    public String getBairro() {
        return bairro;
    }

    public String getLocalidade() {
        return localidade;
    }

    public String getEstado() {
        return estado;
    }

    public EstadoUF getEstadoUF() {
        return estadoUF;
    }

}