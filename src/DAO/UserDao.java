package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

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

			System.out.println("Insert feito com sucesso");


		}catch(SQLException e) {
			System.out.println("Erro:"+e);
		}finally{
			connection.close();
		};
	}

	public List<User> select() throws SQLException {
		try {
			List<User> users = new ArrayList<User>();

			PreparedStatement stmt = this.connection.prepareStatement("select * from tbuser");
			ResultSet rs = stmt.executeQuery();

			while(rs.next()) {
				User user1 = new User();
				user1.setIdUser(rs.getInt(1));
				user1.setNome(rs.getString(2));
				user1.setEmail(rs.getString(3));
				user1.setSenha(rs.getString(4));
				user1.setDataNasc(rs.getString(5));
				user1.setCep(rs.getString(6));

				users.add(user1);
			}
			rs.close();
			stmt.close();

			return users;

		}catch(SQLException e) {
			throw new RuntimeException();
		}finally {
			connection.close();
		}
	}

	public void update(User user) throws SQLException{

		String sql = "update tbuser set nome = ? , email = ? , senha = ? , dataNasc = ? , cep = ? where idUser = ?";

		try {

			PreparedStatement stmt = connection.prepareStatement(sql);

			stmt.setString(1, user.getNome());
			stmt.setString(2, user.getEmail());
			stmt.setString(3, user.getSenha());
			stmt.setString(4, user.getDataNasc());
			stmt.setString(5, user.getCep());
			stmt.setInt(6, user.getIdUser());

			stmt.execute();
			stmt.close();
			System.out.println("Update feito com sucesso");

		}catch(SQLException e) {
			throw new RuntimeException();
		}finally{
			connection.close();
		}
	}
	public void delete(User user) throws SQLException{
		
		String sql = "delete from tbuser where idUser = ?";
		try {
			PreparedStatement stmt = connection.prepareStatement(sql);
			
			stmt.setInt(1,user.getIdUser());
			
			stmt.execute();
			stmt.close();
			System.out.println("Delete feito com sucesso");
			
		}catch(SQLException e) {
			throw new RuntimeException();
		}finally {
			connection.close();
		}
	}

}


