package br.com.soap_certidao;

import br.com.soap_certidao.servico.CertidaoNascimentoImpl;
import jakarta.xml.ws.Endpoint;

/**
 * Hello world!
 *
 */
public class App {
	public static void main(String[] args) {
		System.out.println("Hello World!");
		
		CertidaoNascimentoImpl certidaoNascimento= new CertidaoNascimentoImpl();
		Endpoint.publish("http://localhost:8085/servico/certidao", certidaoNascimento);
		System.out.println("Serviço publicado com sucesso!");
	}
}
