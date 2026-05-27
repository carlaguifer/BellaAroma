package SENAI.Ipiranga.com.bellaAroma.Services;

import java.nio.charset.Charset;
import java.util.Optional;

import org.apache.commons.codec.binary.Base64;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import SENAI.Ipiranga.com.bellaAroma.Model.Funcionario;
import SENAI.Ipiranga.com.bellaAroma.Model.UsuarioLogin;
import SENAI.Ipiranga.com.bellaAroma.Repository.FuncionarioRepository;



@Service

public class FuncionarioService {
	
	@Autowired
	private FuncionarioRepository repository;
	
	public Funcionario cadastrarFuncionario(Funcionario funcionario) {
		BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
		String senhaEncoder = encoder .encode(funcionario.getSenha());
		funcionario.setSenha(senhaEncoder);
		return repository.save(funcionario);
	}
	public Optional<UsuarioLogin> logar(Optional<UsuarioLogin>user){
		BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
		Optional<Funcionario> usuario = repository.findByFuncionario(user.get().getUsuario());
		
		if(usuario.isPresent()) {
			if(encoder.matches(user.get().getSenha(), usuario.get().getSenha())) {
				String auth = user.get().getUsuario()+":"+user.get().getSenha();
				byte[] encodedAuth = Base64.encodeBase64(auth.getBytes(Charset.forName("US-ASCII")));
				String authHeader = "Basic" + new String(encodedAuth);
				user.get().setToken(authHeader);
				user.get().setId(usuario.get().getIdFuncionario());
				user.get().setNome(usuario.get().getNome());
				user.get().setFoto(usuario.get().getFoto());
				return user;
			}
		}
		return null;
	}

	}

