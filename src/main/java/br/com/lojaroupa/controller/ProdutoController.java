package br.com.lojaroupa.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.google.gson.Gson;

import br.com.lojaroupa.dao.ProdutoDAO;
import br.com.lojaroupa.model.Produto;

@WebServlet("/produtos")
public class ProdutoController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		ProdutoDAO dao = new ProdutoDAO();
		List<Produto> listaProdutos = dao.listarTodos();
		
		Gson gson = new Gson();
		String json = gson.toJson(listaProdutos);
		
		response.setContentType("application/json");
		response.setCharacterEncoding("UTF-8");
		
		response.getWriter().write(json);
	}
}