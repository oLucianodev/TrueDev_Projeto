package br.com.trudev.ecommerce.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import br.com.trudev.ecommerce.model.Categoria;
import br.com.trudev.ecommerce.service.categoria.ICategoriaService;

@RestController
public class CategoriaController {
	
	@Autowired
	private ICategoriaService catServ;
	
	@GetMapping("/categorias")
	public ResponseEntity <List<Categoria>> recuperarTodos(){
		return ResponseEntity.ok(catServ.listarTudo());
	  }
	
	@PostMapping("/categorias")
	public ResponseEntity <Categoria> adicioanarNova(@RequestBody Categoria nova) {
	
			Categoria result = catServ.criarCategoria(nova);
			if(result != null) {
			return ResponseEntity.status(201).body(result);
			} 
		    return ResponseEntity.badRequest().build();
	}
	@PutMapping("/categoria/{id}")
	public ResponseEntity<Categoria> alterarcategoria(@RequestBody Categoria categoria, @PathVariable Integer id){
	 categoria.setId(id);

		 Categoria result = catServ.alterar(categoria);
		 if(result != null) {
			 return ResponseEntity.ok(result);
			 
		 }
	return ResponseEntity.badRequest().build();
	}
	@DeleteMapping("/categorias/{id}")
	public ResponseEntity<?> removerCategoria(@PathVariable Integer id){
		catServ.apagarCategoria(id);
		return ResponseEntity.ofNullable("Removed");
	}
	
	
	

}
