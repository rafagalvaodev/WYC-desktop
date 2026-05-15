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
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import model.Usuario;

public class TelaCadastro extends JFrame {

    public TelaCadastro() {
        setTitle("WYC - Cadastro");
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
        JLabel register = criarLink("Register", 760, 20, 100, Color.BLACK);

        home.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                new TelaInicial().setVisible(true);
                TelaCadastro.this.dispose();
            }
        });

        login.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                new TelaLogin().setVisible(true);
                TelaCadastro.this.dispose();
            }
        });

        register.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                new TelaCadastro().setVisible(true);
                TelaCadastro.this.dispose();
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

        JLabel titulo = new JLabel(" Crie sua conta ", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 22));
        titulo.setBounds(90, 35, 200, 30);

        JLabel lblNome = new JLabel("Nome");
        lblNome.setBounds(60, 100, 120, 20);

        JTextField txtNome = new JTextField();
        txtNome.setBounds(60, 125, 260, 30);

        JLabel lblEmail = new JLabel("Email");
        lblEmail.setBounds(60, 155, 120, 20);

        JTextField txtEmail = new JTextField();
        txtEmail.setBounds(60, 180, 260, 30);

        JLabel lblSenha = new JLabel("Password");
        lblSenha.setBounds(60, 210, 120, 20);

        JPasswordField txtSenha = new JPasswordField();
        txtSenha.setBounds(60, 235, 260, 30);

        JButton btnRegistrar = new JButton("Registrar - se");
        btnRegistrar.setBounds(80, 305, 220, 40);
        btnRegistrar.setBackground(roxo);
        btnRegistrar.setForeground(Color.WHITE);
        btnRegistrar.setFocusPainted(false);
        btnRegistrar.setBorderPainted(false);

        JLabel textoConta = new JLabel("Não tem uma conta? ");
        textoConta.setBounds(70, 355, 130, 20);
        textoConta.setFont(new Font("Arial", Font.PLAIN, 12));

        JLabel linkRegistro = new JLabel(" Registre - se aqui");
        linkRegistro.setBounds(190, 355, 130, 20);
        linkRegistro.setForeground(roxo);
        linkRegistro.setFont(new Font("Arial", Font.PLAIN, 12));
        linkRegistro.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JLabel textoLogin = new JLabel("Lembrou a senha? ");
        textoLogin.setBounds(85, 380, 120, 20);
        textoLogin.setFont(new Font("Arial", Font.PLAIN, 12));

        JLabel linkLogin = new JLabel(" Faça login");
        linkLogin.setBounds(195, 380, 100, 20);
        linkLogin.setForeground(roxo);
        linkLogin.setFont(new Font("Arial", Font.PLAIN, 12));
        linkLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btnRegistrar.addActionListener(e -> {
            String nome = txtNome.getText();
            String email = txtEmail.getText();
            String senha = new String(txtSenha.getPassword());

            if (nome.isEmpty() || email.isEmpty() || senha.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Preencha todos os campos.");
            } else {
                Usuario usuario = new Usuario(nome, email, senha, "Paciente");

                UsuarioDAO dao = new UsuarioDAO();
                dao.cadastrar(usuario);

                JOptionPane.showMessageDialog(this, "Cadastro realizado com sucesso!");

                new TelaLogin().setVisible(true);
                TelaCadastro.this.dispose();
            }
        });

        linkRegistro.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                new TelaCadastro().setVisible(true);
                TelaCadastro.this.dispose();
            }
        });

        linkLogin.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                new TelaLogin().setVisible(true);
                TelaCadastro.this.dispose();
            }
        });

        card.add(titulo);
        card.add(lblNome);
        card.add(txtNome);
        card.add(lblEmail);
        card.add(txtEmail);
        card.add(lblSenha);
        card.add(txtSenha);
        card.add(btnRegistrar);
        card.add(textoConta);
        card.add(linkRegistro);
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
        link.setOpaque(false);
        return link;
    }
}