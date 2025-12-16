package br.com.lojaroupa.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/gerenciar-produtos")
public class GerenciarProdutosServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
		
        if (request.getSession().getAttribute("funcionarioLogado") == null) {
            response.sendRedirect(request.getContextPath() + "/home");
            return;
        }

		request.getRequestDispatcher("/index.jsp").forward(request, response);
	}
}