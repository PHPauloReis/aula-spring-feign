package br.edu.unime.loja.controller;

import br.edu.unime.loja.dto.CadastroDTO;
import br.edu.unime.loja.dto.EnderecoViaCepDTO;
import br.edu.unime.loja.http.ViaCepClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class ViaCepController {

    @Autowired
    ViaCepClient viaCepClient;

    @GetMapping("/viacep/{cep}")
    public String obterEnderecoAtravesDoCep(@PathVariable String cep) {
        EnderecoViaCepDTO endereco = viaCepClient.obterEnderecoAtravesDoCep(cep);

        return "Você mora na rua: " + "%s, %s/%s.".formatted(
                endereco.getLogradouro(), endereco.getLocalidade(), endereco.getUf()
        );
    }

    @PostMapping("/cadastro")
    public String realizarCadastro(@RequestBody CadastroDTO dados) {

        EnderecoViaCepDTO endereco = viaCepClient.obterEnderecoAtravesDoCep(dados.getCep());

        if (endereco.getLogradouro().isEmpty()) {
            return "Não foi possível obter o endereço, pois o CEP informado é de uma cidade com CEP genérico!";
        }

        return "Usuário: %s mora em: %s".formatted(dados.getNome(), endereco.getLogradouro());
    }

}
