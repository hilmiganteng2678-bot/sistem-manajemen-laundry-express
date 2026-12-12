package laundry.view;

import laundry.service.AuthService;
import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {
    private AuthService authService;
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;

    public LoginFrame() {
        authService = new AuthService();

        setTitle("Login - Sistem Manajemen Laundry Express");
        setSize(380, 230);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel lblJudul = new JLabel("LAUNDRY EXPRESS", SwingConstants.CENTER);
        lblJudul.setFont(new Font("SansSerif", Font.BOLD, 16));
        lblJudul.setBorder(BorderFactory.createEmptyBorder(15, 0, 5, 0));
        add(lblJudul, BorderLayout.NORTH);

        JPanel panelForm = new JPanel(new GridLayout(2, 2, 10, 10));
        panelForm.setBorder(BorderFactory.createEmptyBorder(10, 25, 10, 25));

        panelForm.add(new JLabel("Username:"));
        txtUsername = new JTextField();
        panelForm.add(txtUsername);

        panelForm.add(new JLabel("Password:"));
        txtPassword = new JPasswordField();
        panelForm.add(txtPassword);

        add(panelForm, BorderLayout.CENTER);

        JPanel panelTombol = new JPanel();
        btnLogin = new JButton("Login");
        panelTombol.add(btnLogin);
        add(panelTombol, BorderLayout.SOUTH);

        btnLogin.addActionListener(e -> prosesLogin());
    }

    private void prosesLogin() {
        String user = txtUsername.getText();
        String pass = new String(txtPassword.getPassword());

        String role = authService.login(user, pass);
        if (role != null) {
            new MainFrame(role).setVisible(true);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, 
                "Username atau Password salah!\n(Gunakan admin/admin123 atau client/client123)", 
                "Login Gagal", JOptionPane.ERROR_MESSAGE);
        }
    }
}
