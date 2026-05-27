package SENAI.Ipiranga.com.bellaAroma.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;



import SENAI.Ipiranga.com.bellaAroma.Model.Funcionario;
import SENAI.Ipiranga.com.bellaAroma.Model.UsuarioLogin;
import SENAI.Ipiranga.com.bellaAroma.Repository.FuncionarioRepository;
import SENAI.Ipiranga.com.bellaAroma.Services.FuncionarioService;


@RestController
@CrossOrigin(origins="*", allowedHeaders="*")
@RequestMapping("/funcionario")
public class FuncionarioController {
@Autowired
	private FuncionarioRepository repository;
@Autowired
	private FuncionarioService funcionarioService;
@GetMapping
public ResponseEntity<List<Funcionario>> getAll(){
	return ResponseEntity.ok(repository.findAll());
}

@GetMapping("/{id}")
	public ResponseEntity<Funcionario> getById(@PathVariable long id){
		return repository.findById(id).map(resp->ResponseEntity.ok(resp)).orElse(ResponseEntity.notFound().build());
}
@GetMapping("/{nome}")
public ResponseEntity<Funcionario> getByNome(@PathVariable String nome){
	return repository.findAllByNomeContainingIgnorCase(nome).map(resp->ResponseEntity.ok(resp)).orElse(ResponseEntity.notFound().build());
}
@GetMapping("/{status}")
public ResponseEntity<Funcionario> getByStatus(@PathVariable String status){
	return repository.findBystatus(status).map(resp->ResponseEntity.ok(resp)).orElse(ResponseEntity.notFound().build());
}
@PostMapping("/cadatrar")
	public ResponseEntity<Funcionario> post(@RequestBody Funcionario funcionario){
		return ResponseEntity.status(HttpStatus.CREATED).body(funcionarioService.cadastrarFuncionario(funcionario));
}
@PostMapping("/logar")
	public ResponseEntity<UsuarioLogin> autentication(@RequestBody Optional<UsuarioLogin>user){
	return funcionarioService.logar(user).map(resp->ResponseEntity.ok(resp)).orElse(ResponseEntity.status(HttpStatus.UNAUTHORIZED).build());
}
@PutMapping
	public ResponseEntity<Funcionario> put(@RequestBody Funcionario funcionario){
	return ResponseEntity.ok(repository.save(funcionario));
}
@DeleteMapping("/{id}")
public void delete(@PathVariable long id) {
	repository.deleteById(id);
}
}






