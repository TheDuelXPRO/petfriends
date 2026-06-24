package br.com.petfriends.domain.valueobject;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.util.Objects;

@Embeddable
public class Endereco {

    @Column(nullable = false) private String logradouro;
    @Column(nullable = false) private String numero;
    @Column                   private String complemento;
    @Column(nullable = false) private String cidade;
    @Column(nullable = false) private String uf;
    @Column(nullable = false) private String cep;

    protected Endereco() {}

    public Endereco(String logradouro, String numero, String complemento,
                    String cidade, String uf, String cep) {
        if (cep == null || !cep.matches("\\d{8}"))
            throw new IllegalArgumentException("CEP informado é inválido");
        this.logradouro = logradouro; this.numero = numero; this.complemento = complemento;
        this.cidade = cidade; this.uf = uf; this.cep = cep;
    }

    public String getLogradouro() { return logradouro; }
    public String getNumero() { return numero; }
    public String getComplemento() { return complemento; }
    public String getCidade() { return cidade; }
    public String getUf() { return uf; }
    public String getCep() { return cep; }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Endereco)) return false;
        Endereco outro = (Endereco) o;
        return Objects.equals(cep, outro.cep) && Objects.equals(logradouro, outro.logradouro)
                && Objects.equals(numero, outro.numero);
    }

    @Override
    public int hashCode() { return Objects.hash(cep, logradouro, numero); }
}
