package SENAI.Ipiranga.com.bellaAroma.Repository;



import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import SENAI.Ipiranga.com.bellaAroma.Model.Vendas;

@Repository
public interface VendasRepository extends JpaRepository<Vendas, Long>{
public List<Vendas> findByIdVendas (long idVendas);
public List<Vendas> findByValor (BigDecimal valor);
public List<Vendas> findByComissao (BigDecimal comissao);

}
