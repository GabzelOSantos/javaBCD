package view;

import bcd.Conexao;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class Frame extends JFrame{
    public void criarFrame(){
        JFrame frame = new JFrame("Tela de Cadastro");
        frame.setSize(300, 400);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.setBackground(Color.BLACK);

        JLabel labelNome = new JLabel("Nome");
        labelNome.setBounds(20,30,150,40);

        JTextField nome = new JTextField();
        nome.setBounds(20,60,250,40);

        JLabel labelEmail = new JLabel("Email");
        labelEmail.setBounds(20,110,150,40);

        JTextField email = new JTextField();
        email.setBounds(20,140,250,40);

        JButton enviar = new JButton("Enviar");
        enviar.setBounds(65, 200, 150, 40);

        frame.add(labelNome);
        frame.add(nome);

        frame.add(labelEmail);
        frame.add(email);

        frame.add(enviar);

        enviar.addActionListener(e -> {
            String sql = "INSERT INTO usuario(nome, email) VALUES (?, ?)";

            String nomeUsuario = labelNome.getText();
            String emailUsuario = labelEmail.getText();

            try{
                // Conexão com o Banco

                Connection conexao = Conexao.conectar();
                PreparedStatement ps = conexao.prepareStatement(sql);

                ps.setString(1, nomeUsuario);
                ps.setString(2, emailUsuario);

                ps.executeUpdate();

                JOptionPane.showMessageDialog(null, "Usuário salvo com sucesso!");

                ps.close();
                conexao.close();

            } catch (Exception ex) {
                throw new RuntimeException(ex);
            }
        });

        frame.setVisible(true);
    }
}
