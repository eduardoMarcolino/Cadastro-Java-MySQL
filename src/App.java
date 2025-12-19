import java.sql.SQLException;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import com.google.gson.Gson;

import DAO.EnderecoDao;
import DAO.UserDao;
import Model.Endereco;
import Model.User;

public class App {

	public static void main(String[] args) throws Exception {
		User user = new User();
		
		user.setNome("edu");
		user.setEmail("edu@gmail.com");
		user.setSenha("1234567");
		user.setDataNasc("2008-04-26");
		user.setCep("08295370");
		
		UserDao userDao = new UserDao();
		
		userDao.insert(user);
		
		String url = "https://viacep.com.br/ws/"+user.getCep()+"/json/";
		
		HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url)).build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        
        Endereco endereco = new Gson().fromJson(response.body(), Endereco.class);
        
        EnderecoDao endDao = new EnderecoDao();
        
        endereco.setNumLogra(843);
        endereco.setComplemento("casa 6");
        endDao.insert(endereco);
		
	}

}
