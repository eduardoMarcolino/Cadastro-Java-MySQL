package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import Model.Endereco;

public class EnderecoDao {
	
	private Connection connection;
	
	public EnderecoDao() {
		this.connection = new ConnectionFactory().getConnection();
	}
	
	public void insert(Endereco end) throws SQLException {
		try {
			String sql = "insert into tbendereco (logradouro,numLogra,complemento,localidade,uf)"+
					"values(?,?,?,?,?)";
			
			PreparedStatement stmt = connection.prepareStatement(sql);
			
			stmt.setString(1, end.getLogradouro());
			stmt.setInt(2, end.getNumLogra());
			stmt.setString(3, end.getComplemento());
			stmt.setString(4, end.getLocalidade());
			stmt.setString(5, end.getUf());
			
			stmt.execute();
			stmt.close();
			
			System.out.println("Insert feito");
			
		}catch(SQLException e) {
			System.out.println("Erro:"+e);
		}finally{
			connection.close();
		}
	}
	
}
