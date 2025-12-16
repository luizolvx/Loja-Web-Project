package br.com.lojaroupa.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.LocalDateTime;

import br.com.lojaroupa.model.ItemCarrinho;
import br.com.lojaroupa.model.Pedido;
import br.com.lojaroupa.util.ConnectionFactory; // Mantendo o seu import original


public class PedidoDAO {

    public PedidoDAO() {
    }

    public Pedido salvarPedido(Pedido pedido) {
        
        Connection conn = null;
        PreparedStatement stmtPedido = null;
        PreparedStatement stmtItem = null;
        ResultSet rs = null;
        
        String sqlPedido = "INSERT INTO pedidos (idCliente, idFuncionario, dataPedido, valorTotal, entregaEndereco, statusPedido, tipoFrete, entregaCEP, entregaTelefone) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        String sqlItem = "INSERT INTO detalhes_pedido_venda (idPedido, idProduto, quantidade, preco_unitario_na_compra) VALUES (?, ?, ?, ?)";

        try {
            conn = new ConnectionFactory().getConnection();
            
            conn.setAutoCommit(false); 

            stmtPedido = conn.prepareStatement(sqlPedido, Statement.RETURN_GENERATED_KEYS);

            stmtPedido.setInt(1, pedido.getIdCliente()); 
            
            if (pedido.getIdFuncionario() != null) {
                stmtPedido.setInt(2, pedido.getIdFuncionario());
            } else {
                stmtPedido.setNull(2, java.sql.Types.INTEGER);
            }
            
            stmtPedido.setTimestamp(3, Timestamp.valueOf(LocalDateTime.now()));
            

            stmtPedido.setBigDecimal(4, pedido.getValorTotal()); 
            stmtPedido.setString(5, pedido.getEntregaEndereco()); 
            stmtPedido.setString(6, "NOVO"); 
            
            stmtPedido.setInt(7, pedido.getTipoFrete()); 
            stmtPedido.setString(8, pedido.getEntregaCEP()); 
            stmtPedido.setString(9, pedido.getEntregaTelefone()); 
            
            stmtPedido.executeUpdate();
            
            rs = stmtPedido.getGeneratedKeys();
            int idPedidoGerado = 0;
            if (rs.next()) {
                idPedidoGerado = rs.getInt(1);
                pedido.setIdPedido(idPedidoGerado);
            } else {
                 throw new SQLException("Falha ao obter ID do pedido. Nenhuma chave gerada.");
            }

            stmtItem = conn.prepareStatement(sqlItem);
            
            for (ItemCarrinho item : pedido.getItens()) {
                if (item.getProduto() == null || item.getProduto().getIdProduto() == 0) {
                     throw new RuntimeException("Item do carrinho sem dados de Produto válidos.");
                }
                
                stmtItem.setInt(1, idPedidoGerado);
                stmtItem.setInt(2, item.getProduto().getIdProduto());
                stmtItem.setInt(3, item.getQuantidade()); 
                stmtItem.setBigDecimal(4, item.getProduto().getPreco()); 
                
                stmtItem.addBatch();
            }
            
            stmtItem.executeBatch();

            conn.commit(); 
            
            return pedido;

        } catch (SQLException e) {
            try {
                if (conn != null) {
                    conn.rollback();
                }
            } catch (SQLException ex) {
            }
            throw new RuntimeException("Erro ao salvar o pedido no banco: " + e.getMessage(), e);
        } finally {
            try {
                if (conn != null) conn.setAutoCommit(true);
                if (rs != null) rs.close();
                if (stmtPedido != null) stmtPedido.close();
                if (stmtItem != null) stmtItem.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
            }
        }
    }
}