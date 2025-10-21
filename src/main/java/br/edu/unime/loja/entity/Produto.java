package br.edu.unime.loja.entity;

import br.edu.unime.loja.entity.Usuario;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Produto {
    private String codigo;
    private String nome;
    private String fabricante;
    private double preco;
    private Usuario usuario;
}
