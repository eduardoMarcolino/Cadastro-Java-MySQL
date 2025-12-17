package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import Model.User;

public class UserDao {
	
	private Connection connection;
	
	public UserDao() {
		this.connection = new ConnectionFactory().getConnection();
	}
	
	public void insert(User user) throws SQLException {
		
		try {
			String sql = "insert into tbuser (nome,email,senha,dataNasc,cep)"+
						"values(?,?,?,?,?)";
			
			PreparedStatement stmt = connection.prepareStatement(sql);
			
			stmt.setString(1, user.getNome());
			stmt.setString(2, user.getEmail());
			stmt.setString(3, user.getSenha());
			stmt.setString(4, user.getDataNasc());
			stmt.setString(5, user.getCep());
			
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
