package br.com.lojaroupa.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {

	public Connection getConnection() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			

			return DriverManager.getConnection(
					"jdbc:mysql://localhost:3306/lojaroupa?useTimezone=true&serverTimezone=UTC&connectTimeout=5000",
					"root", 
					"");
			
		} catch (ClassNotFoundException | SQLException e) {
			throw new RuntimeException("Erro na conexão com o banco: ", e);
		}
	}
	
	public static void main(String[] args) {
		try {
			new ConnectionFactory().getConnection();
			System.out.println("✅ Conexão aberta com sucesso!");
		} catch (Exception e) {
			System.out.println("❌ Falha na conexão.");
			e.printStackTrace();
		}
	}
}
