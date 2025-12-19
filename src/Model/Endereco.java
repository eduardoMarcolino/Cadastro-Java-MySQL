package Model;

public class Endereco {
	private int idEndereco;
	private String logradouro;
	private int numLogra;
	private String complemento;
	private String localidade;
	private String uf;
	private int idUser;

	//get e set idEndereco
	public int getIdEndereco() {
		return idEndereco;
	}
	
	public void setIdEndereco(int idEndereco) {
		this.idEndereco = idEndereco;
	}
	
	//get e set logradouro
	public String getLogradouro() {
		return logradouro;
	}
	
	public void setLogradouro(String logradouro) {
		this.logradouro = logradouro;
	}
	
	//get e set numLogra
	public int getNumLogra() {
		return numLogra;
	}
	
	public void setNumLogra(int numLogra) {
		this.numLogra = numLogra;
	}
	
	//get e set complemento
	public String getComplemento() {
		return complemento;
	}
	
	public void setComplemento(String complemento) {
		this.complemento = complemento;
	}
	
	//get e set cidade
	public String getLocalidade() {
		return localidade;
	}

	public void setLocalidade(String localidade) {
		this.localidade = localidade;
	}
	
	//get e set estado
	public String getUf() {
		return uf;
	}

	public void setUf(String uf) {
		this.uf = uf;
	}
	
	//get e set idUser
	public int getIdUser() {
		return idUser;
	}

	public void setIdUser(int idUser) {
		this.idUser = idUser;
	}
	
}
