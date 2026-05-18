package SENAI.Ipiranga.com.bellaAroma.Model;



import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "vendas")

public class Vendas {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long idVendas;
	private BigDecimal valor;
	private String formapagamento;
	private BigDecimal comissao;
	
	@ManyToOne
	@JsonIgnoreProperties("vendas")
	private Funcionario funcionario;
	
	@ManyToOne
	@JsonIgnoreProperties("vendas")
	private Produto produto;
	
	public long getIdVendas() {
		return idVendas;
	}
	public void setIdVendas(long idVendas) {
		this.idVendas = idVendas;
	}
	public BigDecimal getValor() {
		return valor;
	}
	public void setValor(BigDecimal valor) {
		this.valor = valor;
	}
	public String getFormapagamento() {
		return formapagamento;
	}
	public void setFormapagamento(String formapagamento) {
		this.formapagamento = formapagamento;
	}
	public BigDecimal getComissao() {
		return comissao;
	}
	public void setComissao(BigDecimal comissao) {
		this.comissao = comissao;
	}
	
	

}
