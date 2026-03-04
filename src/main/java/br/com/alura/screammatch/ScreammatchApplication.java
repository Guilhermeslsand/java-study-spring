package br.com.alura.screammatch;

import br.com.alura.screammatch.model.DadosSegmentos;
import br.com.alura.screammatch.service.ConverteDados;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import br.com.alura.screammatch.service.ConsumoApi;

@SpringBootApplication
public class ScreammatchApplication implements  CommandLineRunner{

	public static void main(String[] args) {
		SpringApplication.run(ScreammatchApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		ConsumoApi consumoApi = new ConsumoApi();
		var json = consumoApi.obterDados("https://api-backend-dev.acertolegal.com.br/segmento/lista");
		System.out.println(json);
		ConverteDados conversor = new ConverteDados();
		DadosSegmentos dados = conversor.obterDados(json, DadosSegmentos.class);
		System.out.println(dados);
	}

}
