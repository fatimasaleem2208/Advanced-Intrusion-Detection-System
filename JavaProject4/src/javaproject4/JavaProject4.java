/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaproject4;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

abstract class User {

    protected String username;
    protected String password;

    public User(String username, String password) {

        this.username = username;
        this.password = password;
    }

    public abstract boolean authenticate(String user, String pass);
}
interface SecurityFeatures {

    void intrusionAlert();

    void logActivity(String activity);
}
class Admin extends User implements SecurityFeatures {

    private static final int MAX_ATTEMPTS = 3;

    private int failedAttempts = 0;

    private ArrayList<String> logs = new ArrayList<>();

    public Admin(String username, String password) {

        super(username, password);
    }

    @Override
    public boolean authenticate(String user, String pass) {

        if (username.equals(user) && password.equals(pass)) {

            logActivity("Successful Login Attempt");

            failedAttempts = 0;

            return true;
        }

        else {

            failedAttempts++;

            logActivity("Failed Login Attempt");

            if (failedAttempts >= MAX_ATTEMPTS) {

                intrusionAlert();
            }

            return false;
        }
    }

    @Override
    public void intrusionAlert() {

        JOptionPane.showMessageDialog(
                null,
                "====================================\n"
              + " INTRUSION DETECTED\n"
              + " Unauthorized Access Attempt\n"
              + " System Has Been Locked\n"
              + "====================================",
                "SECURITY ALERT",
                JOptionPane.ERROR_MESSAGE
        );

        logActivity("Intrusion Detected - System Locked");
    }

    @Override
    public void logActivity(String activity) {

        DateTimeFormatter dtf =
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        String time = LocalDateTime.now().format(dtf);

        logs.add(activity + " | " + time);
    }

    public int getAttemptsLeft() {

        return MAX_ATTEMPTS - failedAttempts;
    }

    public boolean isBlocked() {

        return failedAttempts >= MAX_ATTEMPTS;
    }

    public ArrayList<String> getLogs() {

        return logs;
    }
}
public class JavaProject4 extends JFrame
        implements ActionListener {
    JLabel titleLabel;
    JLabel userLabel;
    JLabel passLabel;
    JLabel statusLabel;
    JLabel attemptLabel;

    JTextField userField;

    JPasswordField passField;

    JButton loginButton;
    JButton clearButton;
    JButton forgotButton;
    JButton viewLogsButton;

    JCheckBox showPassword;
    JCheckBox rememberMe;

    JTextArea logArea;

    JScrollPane scrollPane;

    Admin admin = new Admin("admin", "1234");

    public JavaProject4() {
        setTitle("Advanced Intrusion Detection System");

        setSize(850, 600);

        setLayout(null);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        getContentPane().setBackground(new Color(15, 15, 15));
        titleLabel =
                new JLabel("ADVANCED INTRUSION DETECTION SYSTEM");

        titleLabel.setBounds(170, 20, 550, 40);

        titleLabel.setForeground(Color.GREEN);

        titleLabel.setFont(
                new Font("Consolas", Font.BOLD, 28)
        );
        userLabel = new JLabel("Username");

        userLabel.setBounds(100, 100, 150, 30);

        userLabel.setForeground(Color.WHITE);

        userLabel.setFont(new Font("Arial", Font.BOLD, 16));

        userField = new JTextField();

        userField.setBounds(250, 100, 250, 35);

        userField.setFont(new Font("Arial", Font.PLAIN, 15));
        passLabel = new JLabel("Password");

        passLabel.setBounds(100, 160, 150, 30);

        passLabel.setForeground(Color.WHITE);

        passLabel.setFont(new Font("Arial", Font.BOLD, 16));

        passField = new JPasswordField();

        passField.setBounds(250, 160, 250, 35);

        passField.setFont(new Font("Arial", Font.PLAIN, 15));

        showPassword = new JCheckBox("Show Password");

        showPassword.setBounds(250, 210, 150, 30);

        showPassword.setBackground(new Color(15, 15, 15));

        showPassword.setForeground(Color.WHITE);

        rememberMe = new JCheckBox("Remember Me");

        rememberMe.setBounds(400, 210, 150, 30);

        rememberMe.setBackground(new Color(15, 15, 15));

        rememberMe.setForeground(Color.WHITE);
        attemptLabel = new JLabel("Attempts Left: 3");

        attemptLabel.setBounds(250, 250, 250, 30);

        attemptLabel.setForeground(Color.RED);

        attemptLabel.setFont(
                new Font("Arial", Font.BOLD, 16)
        );
        statusLabel = new JLabel("System Secure");

        statusLabel.setBounds(250, 290, 250, 30);

        statusLabel.setForeground(Color.CYAN);

        statusLabel.setFont(
                new Font("Arial", Font.BOLD, 16)
        );
        loginButton = new JButton("LOGIN");

        loginButton.setBounds(70, 360, 150, 45);

        loginButton.setFont(
                new Font("Arial", Font.BOLD, 15)
        );

        clearButton = new JButton("CLEAR");

        clearButton.setBounds(260, 360, 150, 45);

        clearButton.setFont(
                new Font("Arial", Font.BOLD, 15)
        );

        forgotButton = new JButton("FORGOT PASSWORD");

        forgotButton.setBounds(450, 360, 220, 45);

        forgotButton.setFont(
                new Font("Arial", Font.BOLD, 15)
        );

        viewLogsButton = new JButton("VIEW SECURITY LOGS");

        viewLogsButton.setBounds(250, 430, 250, 45);

        viewLogsButton.setFont(
                new Font("Arial", Font.BOLD, 15)
        );

        logArea = new JTextArea();

        logArea.setEditable(false);

        logArea.setBackground(Color.BLACK);

        logArea.setForeground(Color.GREEN);

        logArea.setFont(
                new Font("Monospaced", Font.PLAIN, 13)
        );

        scrollPane = new JScrollPane(logArea);

        scrollPane.setBounds(550, 100, 240, 200);

        scrollPane.setBorder(
                new TitledBorder(
                        BorderFactory.createLineBorder(Color.GREEN),
                        "Security Logs",
                        TitledBorder.LEFT,
                        TitledBorder.TOP,
                        new Font("Arial", Font.BOLD, 14),
                        Color.WHITE
                )
        );
        loginButton.addActionListener(this);

        clearButton.addActionListener(this);

        forgotButton.addActionListener(this);

        showPassword.addActionListener(this);

        viewLogsButton.addActionListener(this);
        add(titleLabel);

        add(userLabel);

        add(passLabel);

        add(userField);

        add(passField);

        add(showPassword);

        add(rememberMe);

        add(attemptLabel);

        add(statusLabel);

        add(loginButton);

        add(clearButton);

        add(forgotButton);

        add(viewLogsButton);

        add(scrollPane);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == showPassword) {

            if (showPassword.isSelected()) {

                passField.setEchoChar((char) 0);

            } else {

                passField.setEchoChar('*');
            }
        }
        if (e.getSource() == loginButton) {

            String username = userField.getText();

            String password =
                    new String(passField.getPassword());

            boolean success =
                    admin.authenticate(username, password);

            if (success) {

                JOptionPane.showMessageDialog(
                        this,
                        "LOGIN SUCCESSFUL\nWelcome Admin",
                        "ACCESS GRANTED",
                        JOptionPane.INFORMATION_MESSAGE
                );

                getContentPane().setBackground(
                        new Color(0, 80, 0)
                );

                statusLabel.setText("System Access Granted");

                statusLabel.setForeground(Color.WHITE);

                if (rememberMe.isSelected()) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Login Credentials Remembered"
                    );
                }

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid Username or Password",
                        "ACCESS DENIED",
                        JOptionPane.ERROR_MESSAGE
                );

                getContentPane().setBackground(
                        new Color(120, 0, 0)
                );

                statusLabel.setText("Unauthorized Access");

                statusLabel.setForeground(Color.YELLOW);
            }
            attemptLabel.setText(
                    "Attempts Left: "
                  + admin.getAttemptsLeft()
            );
            if (admin.isBlocked()) {

                loginButton.setEnabled(false);

                clearButton.setEnabled(false);

                forgotButton.setEnabled(false);

                rememberMe.setEnabled(false);

                showPassword.setEnabled(false);

                statusLabel.setText(
                        "SYSTEM LOCKED"
                );

                statusLabel.setForeground(Color.RED);
            }
        }
        if (e.getSource() == clearButton) {

            userField.setText("");

            passField.setText("");

            rememberMe.setSelected(false);

            showPassword.setSelected(false);

            passField.setEchoChar('*');

            getContentPane().setBackground(
                    new Color(15, 15, 15)
            );

            statusLabel.setText("System Secure");

            statusLabel.setForeground(Color.CYAN);

            JOptionPane.showMessageDialog(
                    this,
                    "Fields Cleared Successfully"
            );
        }
        if (e.getSource() == forgotButton) {

            String[] methods = {
                    "Email Recovery",
                    "Phone Recovery"
            };

            int option =
                    JOptionPane.showOptionDialog(
                            this,
                            "Choose Recovery Method",
                            "Password Recovery",
                            JOptionPane.DEFAULT_OPTION,
                            JOptionPane.INFORMATION_MESSAGE,
                            null,
                            methods,
                            methods[0]
                    );

            if (option == 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "Recovery Link Sent To Email"
                );
            }

            else if (option == 1) {

                JOptionPane.showMessageDialog(
                        this,
                        "OTP Sent To Registered Phone"
                );
            }
        }
        if (e.getSource() == viewLogsButton) {

            logArea.setText("");

            for (String log : admin.getLogs()) {

                logArea.append(log + "\n");
            }
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new JavaProject4();
        });
    } 
}

       