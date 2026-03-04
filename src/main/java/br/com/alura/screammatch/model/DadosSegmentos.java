package br.com.alura.screammatch.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DadosSegmentos(@JsonAlias("id") Integer id,
                             @JsonProperty("descricao") String descricao) {

}
