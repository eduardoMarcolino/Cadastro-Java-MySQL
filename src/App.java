import java.sql.SQLException;
import java.util.List;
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
		UserDao userDao = new UserDao();
		
		
		//Inserindo os dados de forma estatica
		user.setNome("Lucas");
		user.setEmail("Lucas@gmail.com");
		user.setSenha("274693");
		user.setDataNasc("2010-09-01");
		user.setCep("08295370");
		user.setIdUser(2);
		
		//mandando os dados do User pro banco de dados
		//userDao.insert(user);
		/*
		//pegando api do cep
		String url = "https://viacep.com.br/ws/"+user.getCep()+"/json/";
		HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url)).build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        
        //transformando o json pra classe endereço
        Endereco endereco = new Gson().fromJson(response.body(), Endereco.class);
        
        //criando dao do endereço
        EnderecoDao endDao = new EnderecoDao();
        
        //pegando dados complementares do endereço
        endereco.setNumLogra(843);
        endereco.setComplemento("casa 6");
        
        //mandando os dados do endereço pro banco de dados
        endDao.insert(endereco);*/
		
		//userDao.update(user);
		
		userDao.delete(user);
		//pegando dados do banco

		List<User> users = new UserDao().select();
		
		for(User user1 : users) {
			System.out.println(user1.getIdUser()+" "+user1.getNome()+" "+user1.getEmail()+" "+user1.getSenha()+" "+user1.getDataNasc()+" "+user1.getCep());
		}
		
	}

}
