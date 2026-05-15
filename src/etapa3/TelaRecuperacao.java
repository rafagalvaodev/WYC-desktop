/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package etapa3;

/**
 *
 * @author jalapc
 */
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;

public class TelaRecuperacao extends JFrame {

    public TelaRecuperacao() {
        setTitle("WYC - Recuperação");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        Color roxo = new Color(153, 0, 255);

        JPanel tela = new JPanel();
        tela.setLayout(null);
        tela.setBackground(Color.WHITE);

        JPanel navbar = new JPanel();
        navbar.setLayout(null);
        navbar.setBackground(roxo);
        navbar.setBounds(0, 0, 900, 70);

        JLabel logo = new JLabel("WYC");
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("Arial", Font.BOLD, 28));
        logo.setBounds(25, 15, 100, 40);

        JLabel home = criarLink("Home", 600, 20, 60, Color.WHITE);
        JLabel login = criarLink("Login", 680, 20, 60, Color.WHITE);
        JLabel register = criarLink("Register", 760, 20, 100, Color.WHITE);

        home.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                new TelaInicial().setVisible(true);
                TelaRecuperacao.this.dispose();
            }
        });

        login.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                new TelaLogin().setVisible(true);
                TelaRecuperacao.this.dispose();
            }
        });

        register.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                new TelaCadastro().setVisible(true);
                TelaRecuperacao.this.dispose();
            }
        });

        navbar.add(logo);
        navbar.add(home);
        navbar.add(login);
        navbar.add(register);

        JPanel card = new JPanel();
        card.setLayout(null);
        card.setBackground(Color.WHITE);
        card.setBounds(260, 90, 380, 420);
        card.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220), 1));

        JLabel titulo = new JLabel("Recuperação de conta", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 22));
        titulo.setBounds(55, 45, 270, 30);

        JLabel lblEmail = new JLabel("Email");
        lblEmail.setBounds(60, 115, 120, 20);

        JTextField txtEmail = new JTextField();
        txtEmail.setBounds(60, 140, 260, 30);

        JLabel instrucao = new JLabel("<html>Insira seu email e enviaremos instruções para a<br>recuperação</html>");
        instrucao.setFont(new Font("Arial", Font.PLAIN, 12));
        instrucao.setBounds(60, 175, 280, 40);

        JButton btnEnviar = new JButton("Login");
        btnEnviar.setBounds(80, 235, 220, 40);
        btnEnviar.setBackground(roxo);
        btnEnviar.setForeground(Color.WHITE);
        btnEnviar.setFocusPainted(false);
        btnEnviar.setBorderPainted(false);

        JLabel textoCadastro = new JLabel("Não tem uma conta?");
        textoCadastro.setBounds(80, 330, 130, 20);
        textoCadastro.setFont(new Font("Arial", Font.PLAIN, 12));

        JLabel linkCadastro = new JLabel("Registre - se aqui");
        linkCadastro.setBounds(205, 330, 130, 20);
        linkCadastro.setForeground(roxo);
        linkCadastro.setFont(new Font("Arial", Font.PLAIN, 12));
        linkCadastro.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JLabel textoLogin = new JLabel("Lembrou a senha?");
        textoLogin.setBounds(95, 360, 120, 20);
        textoLogin.setFont(new Font("Arial", Font.PLAIN, 12));

        JLabel linkLogin = new JLabel("Faça login");
        linkLogin.setBounds(205, 360, 100, 20);
        linkLogin.setForeground(roxo);
        linkLogin.setFont(new Font("Arial", Font.PLAIN, 12));
        linkLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btnEnviar.addActionListener(e -> {
            if (txtEmail.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Informe seu email.");
            } else {
                JOptionPane.showMessageDialog(this, "Instruções enviadas para o email informado.");
                new TelaLogin().setVisible(true);
                TelaRecuperacao.this.dispose();
            }
        });

        linkCadastro.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                new TelaCadastro().setVisible(true);
                TelaRecuperacao.this.dispose();
            }
        });

        linkLogin.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                new TelaLogin().setVisible(true);
                TelaRecuperacao.this.dispose();
            }
        });

        card.add(titulo);
        card.add(lblEmail);
        card.add(txtEmail);
        card.add(instrucao);
        card.add(btnEnviar);
        card.add(textoCadastro);
        card.add(linkCadastro);
        card.add(textoLogin);
        card.add(linkLogin);

        tela.add(navbar);
        tela.add(card);

        add(tela);
    }

    private JLabel criarLink(String texto, int x, int y, int largura, Color cor) {
        JLabel link = new JLabel(texto, SwingConstants.CENTER);
        link.setForeground(cor);
        link.setFont(new Font("Arial", Font.PLAIN, 14));
        link.setCursor(new Cursor(Cursor.HAND_CURSOR));
        link.setBounds(x, y, largura, 30);
        return link;
    }
}