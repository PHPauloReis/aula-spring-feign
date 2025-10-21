package br.edu.unime.loja.http;

import br.edu.unime.loja.dto.EnderecoViaCepDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "viacep", url = "https://viacep.com.br/ws/")
public interface ViaCepClient {

    @GetMapping("/{cep}/json/")
    EnderecoViaCepDTO obterEnderecoAtravesDoCep(@PathVariable String cep);

}
