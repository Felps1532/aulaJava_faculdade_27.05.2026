package com.example.model.dao;

import javax.swing.JOptionPane;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import com.example.model.Pessoa;
import java.util.ArrayList;

public class PessoaDAO {
    private Connection conn;

    public PessoaDAO(Connection conn) {
        this.conn = conn;
    }

    public void inserir(Pessoa p) {
        String sql = "INSERT INTO pessoas(nome, email) VALUES (?,?)";

        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, p.getNome());
            stmt.setString(2, p.getEmail());
            stmt.execute();
            JOptionPane.showMessageDialog(null,
                    "Pessoa:\n" + p.getNome() + " adicionada ao banco de dados\nID:" + p.getId());
        } catch (SQLException e) {
            System.out.print(e.getMessage());
        }
    }

    public ArrayList<Pessoa> listar() {
        ArrayList<Pessoa> pessoas = new ArrayList<>();
        String sql = "SELECT * FROM pessoas";

        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Pessoa p = new Pessoa();
                p.setId(rs.getInt("id"));
                p.setNome(rs.getString("nome"));
                p.setEmail(rs.getString("email"));
                pessoas.add(p);
            }
            rs.close();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro SQL: " + e.getMessage());
        }

        return pessoas;
    }

    public void update(Pessoa pessoa) {
        String sql = "UPDATE pessoas SET nome = ?, email = ? WHERE id = ?";
        try {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(0, pessoa.getId());
            stmt.setString(1, pessoa.getNome());
            stmt.setString(2, pessoa.getEmail());
            stmt.executeUpdate();
            stmt.close();
            JOptionPane.showMessageDialog(null, "Pessoa cadastrada com sucesso!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro SQL no update()" + e.getMessage());
        }
    }
}
