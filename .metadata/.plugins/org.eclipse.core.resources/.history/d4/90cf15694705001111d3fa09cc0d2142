package br.com.trudev.ecommerce.controller;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import br.com.trudev.ecommerce.model.Usuario;
import br.com.trudev.ecommerce.security.ECToken;
import br.com.trudev.ecommerce.service.usuario.IUsuarioService;


@RestController
@CrossOrigin("*")
public class UsuarioController {
	
	@Autowired
	private IUsuarioService service;
	
	@PostMapping("/usuarios")
	public ResponseEntity<Usuario> cadastrarNovo(@RequestBody Usuario novo){
		Usuario res = service.cadastrarNovo(novo);
		if (res != null) {
			return ResponseEntity.status(201).body(res);
		}
		return ResponseEntity.badRequest().build();
	}
	
	@PutMapping("/usuarios/{id}")
	public ResponseEntity<Usuario> alterarDados(@RequestBody Usuario usuario, @PathVariable Integer id){
		usuario.setIdUsuario(id);
		Usuario res = service.alterarDados(usuario);
		if (res != null) {
			return ResponseEntity.ok(res);
		}
		return ResponseEntity.badRequest().build();
	}

	
	@PostMapping("/login")
	public ResponseEntity<ECToken> realizarLogin(@RequestBody Usuario usuario){
		ECToken token = service.fazerLogin(usuario.getLogin(), usuario.getSenha());
		if (token != null) {
			return ResponseEntity.ok(token);
		}
		return ResponseEntity.status(403).build();
	}
}