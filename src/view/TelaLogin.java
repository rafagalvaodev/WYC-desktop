/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

/**
 *
 * @author jalapc
 */
import dao.UsuarioDAO;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;
import model.Usuario;

public class TelaLogin extends JFrame {

    public TelaLogin() {
        setTitle("WYC - Login");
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

        JLabel home = criarLink("Home", 620, 25, 50, Color.WHITE);
        JLabel login = criarLink("Login", 680, 25, 50, Color.BLACK);
        JLabel register = criarLink("Register", 740, 25, 100, Color.WHITE);

        home.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                new TelaInicial().setVisible(true);
                TelaLogin.this.dispose();
            }
        });

        login.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                new TelaLogin().setVisible(true);
                TelaLogin.this.dispose();
            }
        });

        register.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                new TelaCadastro().setVisible(true);
                TelaLogin.this.dispose();
            }
        });

        navbar.add(logo);
        navbar.add(home);
        navbar.add(login);
        navbar.add(register);

        JPanel card = new JPanel();
        card.setLayout(null);
        card.setBackground(Color.WHITE);
        card.setBounds(260, 90, 380, 400);
        card.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220), 1));

        JLabel titulo = new JLabel("Login");
        titulo.setFont(new Font("Arial", Font.BOLD, 28));
        titulo.setBounds(145, 40, 120, 35);

        JLabel lblEmail = new JLabel("Email");
        lblEmail.setBounds(60, 110, 120, 20);

        JTextField txtEmail = new JTextField();
        txtEmail.setBounds(60, 135, 260, 30);

        JLabel lblSenha = new JLabel("Password");
        lblSenha.setBounds(60, 180, 120, 20);

        JPasswordField txtSenha = new JPasswordField();
        txtSenha.setBounds(60, 205, 260, 30);

        JButton btnLogin = new JButton("Login");
        btnLogin.setBounds(80, 280, 220, 40);
        btnLogin.setBackground(roxo);
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFocusPainted(false);
        btnLogin.setBorderPainted(false);

        JLabel textoCadastro = new JLabel("Não tem uma conta? ");
        textoCadastro.setBounds(80, 335, 130, 20);
        textoCadastro.setFont(new Font("Arial", Font.PLAIN, 12));

        JLabel linkCadastro = new JLabel(" Registre-se aqui");
        linkCadastro.setBounds(205, 335, 120, 20);
        linkCadastro.setForeground(roxo);
        linkCadastro.setFont(new Font("Arial", Font.PLAIN, 12));
        linkCadastro.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JLabel textoRecuperar = new JLabel("Esqueceu a senha? ");
        textoRecuperar.setBounds(80, 365, 130, 20);
        textoRecuperar.setFont(new Font("Arial", Font.PLAIN, 12));

        JLabel linkRecuperar = new JLabel(" Atualizar senha");
        linkRecuperar.setBounds(205, 365, 120, 20);
        linkRecuperar.setForeground(roxo);
        linkRecuperar.setFont(new Font("Arial", Font.PLAIN, 12));
        linkRecuperar.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btnLogin.addActionListener(e -> {

            String email = txtEmail.getText();
            String senha = new String(txtSenha.getPassword());

            if (email.isEmpty() || senha.isEmpty()) {

                JOptionPane.showMessageDialog(this, "Preencha todos os campos.");

            } else {

                UsuarioDAO dao = new UsuarioDAO();

                Usuario usuario = dao.login(email, senha);

                if (usuario != null) {

                    new TelaPerfil(usuario).setVisible(true);
                    TelaLogin.this.dispose();

                } else {

                    JOptionPane.showMessageDialog(this, "Email ou senha inválidos.");

                }
            }
        });

        linkCadastro.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                new TelaCadastro().setVisible(true);
                TelaLogin.this.dispose();
            }
        });

        linkRecuperar.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                new TelaRecuperacao().setVisible(true);
                TelaLogin.this.dispose();
            }
        });

        card.add(titulo);
        card.add(lblEmail);
        card.add(txtEmail);
        card.add(lblSenha);
        card.add(txtSenha);
        card.add(btnLogin);
        card.add(textoCadastro);
        card.add(linkCadastro);
        card.add(textoRecuperar);
        card.add(linkRecuperar);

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
        link.setOpaque(false);
        return link;
    }
}