/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

/**
 *
 * @author jalapc
 */
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;
import model.Usuario;

public class TelaPerfil extends JFrame {
    
    private Usuario usuarioLogado;

    public TelaPerfil(Usuario usuarioLogado) {
        setTitle("WYC - Perfil");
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

        JLabel home = criarLink("Home", 510, 20, 60, Color.WHITE);
        JLabel profile = criarLink("Profile", 570, 20, 70, Color.BLACK);
        JLabel consultas = criarLink("Consultas", 640, 20, 90, Color.WHITE);
        JLabel logout = criarLink("Logout", 735, 20, 80, Color.WHITE);

        home.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                new TelaInicial().setVisible(true);
                TelaPerfil.this.dispose();
            }
        });

        logout.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                new TelaInicial().setVisible(true);
                TelaPerfil.this.dispose();
            }
        });

        navbar.add(logo);
        navbar.add(home);
        navbar.add(profile);
        navbar.add(consultas);
        navbar.add(logout);

        JPanel card = new JPanel();
        card.setLayout(null);
        card.setBackground(Color.WHITE);
        card.setBounds(170, 90, 560, 410);
        card.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220), 1));

        JPanel topo = new JPanel();
        topo.setLayout(null);
        topo.setBackground(new Color(180, 55, 245));
        topo.setBounds(25, 20, 510, 170);

        JPanel avatar = new JPanel();
        avatar.setBackground(new Color(230, 230, 230));
        avatar.setBounds(25, 35, 80, 80);
        avatar.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));

        JLabel titulo = new JLabel("Meu perfil");
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        titulo.setBounds(130, 40, 200, 30);

        JLabel nome = new JLabel(usuarioLogado.getNome());
        nome.setForeground(Color.WHITE);
        nome.setFont(new Font("Arial", Font.BOLD, 13));
        nome.setBounds(130, 75, 150, 20);

        JButton btnAtualizarPerfil = criarBotaoPequeno("Atualizar perfil", 25, 125);
        JButton btnAtualizarSenha = criarBotaoPequeno("Atualizar senha", 135, 125);
        JButton btnHistorico = criarBotaoPequeno("Histórico das consultas", 250, 125);

        topo.add(avatar);
        topo.add(titulo);
        topo.add(nome);
        topo.add(btnAtualizarPerfil);
        topo.add(btnAtualizarSenha);
        topo.add(btnHistorico);

        JLabel info = new JLabel("Informações da conta");
        info.setFont(new Font("Arial", Font.BOLD, 14));
        info.setBounds(45, 225, 200, 20);

        JLabel lblNome = new JLabel("Nome");
        lblNome.setBounds(45, 260, 120, 20);

        JTextField txtNome = new JTextField(usuarioLogado.getNome());
        txtNome.setBounds(45, 285, 150, 30);

        JLabel lblEmail = new JLabel("Email");
        lblEmail.setBounds(220, 260, 120, 20);

        JTextField txtEmail = new JTextField(usuarioLogado.getEmail());
        txtEmail.setBounds(220, 285, 150, 30);

        JLabel lblCargo = new JLabel("Cargo");
        lblCargo.setBounds(395, 260, 120, 20);

        JTextField txtCargo = new JTextField(usuarioLogado.getCargo());
        txtCargo.setBounds(395, 285, 120, 30);

        card.add(topo);
        card.add(info);
        card.add(lblNome);
        card.add(txtNome);
        card.add(lblEmail);
        card.add(txtEmail);
        card.add(lblCargo);
        card.add(txtCargo);

        tela.add(navbar);
        tela.add(card);

        add(tela);
    }

    private JButton criarBotaoPequeno(String texto, int x, int y) {
        JButton botao = new JButton(texto);
        botao.setBounds(x, y, 100, 25);
        botao.setBackground(Color.WHITE);
        botao.setForeground(new Color(153, 0, 255));
        botao.setFont(new Font("Arial", Font.PLAIN, 10));
        botao.setFocusPainted(false);
        botao.setBorderPainted(false);
        return botao;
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