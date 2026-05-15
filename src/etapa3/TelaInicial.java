/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package etapa3;

/**
 *
 * @author jalapc
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class TelaInicial extends JFrame {

    public TelaInicial() {
        setTitle("WYC");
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

        JLabel home = criarLink("Home", 620, 20, Color.BLACK);
        JLabel login = criarLink("Login", 680, 20, Color.WHITE);
        JLabel register = criarLink("Register", 740, 20, Color.WHITE);

        home.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                new TelaInicial().setVisible(true);
                TelaInicial.this.dispose();
            }
        });

        login.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                new TelaLogin().setVisible(true);
                TelaInicial.this.dispose();
            }
        });

        register.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                new TelaCadastro().setVisible(true);
                TelaInicial.this.dispose();
            }
        });

        navbar.add(logo);
        navbar.add(home);
        navbar.add(login);
        navbar.add(register);

        JLabel titulo = new JLabel(
                "<html><center>Bem vindo ao seu<br>gerenciador de saude</center></html>"
        );
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        titulo.setBounds(280, 180, 350, 60);

        JLabel subtitulo = new JLabel(
                "Conectando você a profissionais do conforto da sua casa"
        );
        subtitulo.setFont(new Font("Arial", Font.PLAIN, 20));
        subtitulo.setBounds(150, 260, 650, 30);

        JButton btnCriar = new JButton("Criar conta");
        btnCriar.setBounds(250, 350, 180, 50);
        btnCriar.setBackground(Color.WHITE);
        btnCriar.setForeground(roxo);
        btnCriar.setFocusPainted(false);

        JButton btnEntrar = new JButton("Entrar");
        btnEntrar.setBounds(470, 350, 180, 50);
        btnEntrar.setBackground(roxo);
        btnEntrar.setForeground(Color.WHITE);
        btnEntrar.setFocusPainted(false);

        btnCriar.addActionListener(e -> {
            new TelaCadastro().setVisible(true);
            dispose();
        });

        btnEntrar.addActionListener(e -> {
            new TelaLogin().setVisible(true);
            dispose();
        });

        tela.add(navbar);
        tela.add(titulo);
        tela.add(subtitulo);
        tela.add(btnCriar);
        tela.add(btnEntrar);

        add(tela);
    }

    private JLabel criarLink(String texto, int x, int y, Color cor) {
        JLabel link = new JLabel(texto, SwingConstants.CENTER);
        link.setForeground(cor);
        link.setFont(new Font("Arial", Font.PLAIN, 14));
        link.setCursor(new Cursor(Cursor.HAND_CURSOR));
        link.setBounds(x, y, 100, 30);
        link.setOpaque(false);
        return link;
    }
}
