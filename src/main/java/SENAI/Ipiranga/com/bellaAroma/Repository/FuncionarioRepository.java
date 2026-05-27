package SENAI.Ipiranga.com.bellaAroma.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import SENAI.Ipiranga.com.bellaAroma.Model.Funcionario;

@Repository
public interface FuncionarioRepository extends JpaRepository<Funcionario, Long>{
public List<Funcionario> findAllByNomeContainingIgnorCase(String nome);
public Optional<Funcionario> findById(Long IdFuncionario);
public Optional<Funcionario> fundByusuario(String usuario);
public Optional<Funcionario> findBynPedido(String nPedido);
public Optional<Funcionario> findBystatus(String status);
public Optional<Funcionario> findByFuncionario(String usuario);

}
