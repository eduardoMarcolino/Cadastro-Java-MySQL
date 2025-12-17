import java.sql.SQLException;

import DAO.UserDao;
import Model.User;

public class App {

	public static void main(String[] args) throws SQLException {
		User user = new User();
		
		user.setNome("edu");
		user.setEmail("edu@gmail.com");
		user.setSenha("123456");
		user.setDataNasc("2007-04-26");
		user.setCep("08295370");
		
		UserDao userDao = new UserDao();
		
		userDao.insert(user);
	}

}
