package br.com.trudev.ecommerce.service.usuario;

import br.com.trudev.ecommerce.model.Usuario;
import br.com.trudev.ecommerce.security.ECToken;

public interface IUsuarioService {
	public Usuario cadastrarNovo(Usuario novo);
	public Usuario alterarDados(Usuario usuario);
	public ECToken fazerLogin(String login, String senha);
}