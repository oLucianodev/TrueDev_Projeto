  package br.com.trudev.ecommerce.service.usuario;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import br.com.trudev.ecommerce.dao.UsuarioDAO;
import br.com.trudev.ecommerce.model.Usuario;
import br.com.trudev.ecommerce.security.ECToken;
import br.com.trudev.ecommerce.security.ECTokenUtil;


@Component
public class UsuarioServiceImpl implements IUsuarioService{

	@Autowired
	private UsuarioDAO dao;
	
	@Override
	public Usuario cadastrarNovo(Usuario novo) {
		BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();		
		String novaSenha = encoder.encode(novo.getSenha());
		
		novo.setSenha(novaSenha);
		return dao.save(novo);
	}

	@Override
	public Usuario alterarDados(Usuario usuario) {
		BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();		
		String novaSenha = encoder.encode(usuario.getSenha());
		
		usuario.setSenha(novaSenha);
		return dao.save(usuario);
	}

	@Override
	public ECToken fazerLogin(String login, String senha) {
		// TODO Auto-generated method stub
		Usuario u = dao.findByLogin(login);
		if (u != null) {
			BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
			if (encoder.matches(senha, u.getSenha())) {
				return ECTokenUtil.generateToken(u);
			}
		}
		return null;
	}

}