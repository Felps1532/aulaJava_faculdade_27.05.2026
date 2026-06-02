package com.example;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;

import com.example.model.dao.ConnectionFactory;
import com.example.model.Pessoa;
import com.example.model.dao.PessoaDAO;
import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {

        try {
            Connection conn = ConnectionFactory.getConnection();
            if (conn == null) {
                return;
            }

            String nome = JOptionPane.showInputDialog("Digite o nome da nova Pessoa");
            String email = JOptionPane.showInputDialog("Digite o e-mail da nova Pessoa");

            Pessoa pessoa = new Pessoa(nome, email);
            PessoaDAO pessoaDao = new PessoaDAO(conn);
            pessoaDao.inserir(pessoa);
            ArrayList<Pessoa> pessoas = pessoaDao.listar();
            String pessoasString = "";

            for (Pessoa p : pessoas) {
                pessoasString += p.toString() + "\n\n";
            }
            JOptionPane.showMessageDialog(null, "LISTAR PESSOAS: \n" + pessoasString);

            conn.close();
        } catch (SQLException e) {
            System.out.println("Erro de conexão: " + e.getMessage());
        }
    }
}
