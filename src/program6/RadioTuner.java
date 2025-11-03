package program6;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class RadioTuner extends JFrame {
    private CardLayout cardLayout;
    private JPanel mainPanel;
    private UserManager userManager;
    private StationManager stationManager;
    private RadioStationsPanel radioStationsPanel;

    public RadioTuner() {
        setTitle("Account Information");
        setSize(870, 580);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        userManager = new UserManager();
        stationManager = new StationManager();

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        AccountInfoPanel accountInfoPanel = new AccountInfoPanel();
        LoginPanel loginPanel = new LoginPanel();
        CreateAccountPanel createAccountPanel = new CreateAccountPanel();
        radioStationsPanel = new RadioStationsPanel();
        ConfigurationPanel configurationPanel = new ConfigurationPanel();

        mainPanel.add(accountInfoPanel, "ACCOUNT_INFO");
        mainPanel.add(loginPanel, "LOGIN");
        mainPanel.add(createAccountPanel, "CREATE");
        mainPanel.add(radioStationsPanel, "STATIONS");
        mainPanel.add(configurationPanel, "CONFIG");

        add(mainPanel);
        showAccountInfo();
    }

    public void showAccountInfo() {
        cardLayout.show(mainPanel, "ACCOUNT_INFO");
    }

    public void showLogin() {
        cardLayout.show(mainPanel, "LOGIN");
    }

    public void showCreate() {
        cardLayout.show(mainPanel, "CREATE");
    }

    public void showStations() {
        radioStationsPanel.refreshStations();
        cardLayout.show(mainPanel, "STATIONS");
    }

    public void showConfiguration() {
        cardLayout.show(mainPanel, "CONFIG");
    }

    public UserManager getUserManager() {
        return userManager;
    }

    public StationManager getStationManager() {
        return stationManager;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            RadioTuner tuner = new RadioTuner();
            tuner.setVisible(true);
        });
    }

    // ========== INNER CLASSES ==========

    // Inner class: AccountInfoPanel
    private class AccountInfoPanel extends JPanel {
        public AccountInfoPanel() {
            setLayout(new GridBagLayout());
            setBackground(new Color(230, 235, 245));

            GridBagConstraints gbc = new GridBagConstraints();
            gbc.insets = new Insets(10, 10, 10, 10);

            JLabel titleLabel = new JLabel("Account Information");
            titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
            titleLabel.setForeground(new Color(70, 70, 70));
            gbc.gridx = 0;
            gbc.gridy = 0;
            gbc.gridwidth = 1;
            add(titleLabel, gbc);

            JButton loginButton = new JButton("Login");
            loginButton.setPreferredSize(new Dimension(110, 40));
            loginButton.setFont(new Font("Arial", Font.BOLD, 14));
            loginButton.setForeground(new Color(70, 70, 70));
            loginButton.addActionListener(e -> showLogin());
            gbc.gridy = 1;
            add(loginButton, gbc);

            JButton createButton = new JButton("Create");
            createButton.setPreferredSize(new Dimension(110, 40));
            createButton.setFont(new Font("Arial", Font.BOLD, 14));
            createButton.setForeground(new Color(70, 70, 70));
            createButton.addActionListener(e -> showCreate());
            gbc.gridy = 2;
            add(createButton, gbc);
        }
    }

    // Inner class: LoginPanel
    private class LoginPanel extends JPanel {
        private JTextField usernameField;
        private JPasswordField passwordField;
        private JLabel errorLabel;

        public LoginPanel() {
            setLayout(new GridBagLayout());
            setBackground(new Color(230, 235, 245));

            GridBagConstraints gbc = new GridBagConstraints();
            gbc.insets = new Insets(5, 10, 5, 10);

            errorLabel = new JLabel("The username and password are incorrect.");
            errorLabel.setFont(new Font("Arial", Font.BOLD, 14));
            errorLabel.setForeground(Color.RED);
            errorLabel.setVisible(false);
            gbc.gridx = 0;
            gbc.gridy = 0;
            gbc.gridwidth = 2;
            add(errorLabel, gbc);

            JLabel instructionLabel = new JLabel("Enter your username and password to log in.");
            instructionLabel.setFont(new Font("Arial", Font.BOLD, 14));
            instructionLabel.setForeground(new Color(70, 70, 70));
            gbc.gridy = 1;
            gbc.insets = new Insets(10, 10, 15, 10);
            add(instructionLabel, gbc);

            gbc.gridwidth = 1;
            gbc.insets = new Insets(5, 10, 5, 10);

            JLabel usernameLabel = new JLabel("Username:");
            usernameLabel.setFont(new Font("Arial", Font.BOLD, 14));
            usernameLabel.setForeground(new Color(70, 70, 70));
            gbc.gridx = 0;
            gbc.gridy = 2;
            gbc.anchor = GridBagConstraints.EAST;
            add(usernameLabel, gbc);

            usernameField = new JTextField(20);
            usernameField.setFont(new Font("Arial", Font.PLAIN, 12));
            gbc.gridx = 1;
            gbc.anchor = GridBagConstraints.WEST;
            add(usernameField, gbc);

            JLabel passwordLabel = new JLabel("Password:");
            passwordLabel.setFont(new Font("Arial", Font.BOLD, 14));
            passwordLabel.setForeground(new Color(70, 70, 70));
            gbc.gridx = 0;
            gbc.gridy = 3;
            gbc.anchor = GridBagConstraints.EAST;
            add(passwordLabel, gbc);

            passwordField = new JPasswordField(20);
            passwordField.setFont(new Font("Arial", Font.PLAIN, 12));
            gbc.gridx = 1;
            gbc.anchor = GridBagConstraints.WEST;
            add(passwordField, gbc);

            JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
            buttonPanel.setBackground(new Color(230, 235, 245));

            JButton submitButton = new JButton("Submit");
            submitButton.setPreferredSize(new Dimension(110, 35));
            submitButton.setFont(new Font("Arial", Font.BOLD, 14));
            submitButton.setForeground(new Color(70, 70, 70));
            submitButton.addActionListener(e -> handleLogin());

            JButton cancelButton = new JButton("Cancel");
            cancelButton.setPreferredSize(new Dimension(110, 35));
            cancelButton.setFont(new Font("Arial", Font.BOLD, 14));
            cancelButton.setForeground(new Color(70, 70, 70));
            cancelButton.addActionListener(e -> {
                clearFields();
                showAccountInfo();
            });

            buttonPanel.add(submitButton);
            buttonPanel.add(cancelButton);

            gbc.gridx = 0;
            gbc.gridy = 4;
            gbc.gridwidth = 2;
            gbc.insets = new Insets(15, 10, 10, 10);
            add(buttonPanel, gbc);
        }

        private void handleLogin() {
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());

            if (userManager.validateUser(username, password)) {
                errorLabel.setVisible(false);
                clearFields();
                showStations();
            } else {
                errorLabel.setVisible(true);
            }
        }

        private void clearFields() {
            usernameField.setText("");
            passwordField.setText("");
            errorLabel.setVisible(false);
        }
    }

    // Inner class: CreateAccountPanel
    private class CreateAccountPanel extends JPanel {
        private JTextField usernameField;
        private JPasswordField passwordField;
        private JPasswordField verifyPasswordField;
        private JLabel errorLabel;

        public CreateAccountPanel() {
            setLayout(new GridBagLayout());
            setBackground(new Color(230, 235, 245));

            GridBagConstraints gbc = new GridBagConstraints();
            gbc.insets = new Insets(5, 10, 5, 10);

            errorLabel = new JLabel("");
            errorLabel.setFont(new Font("Arial", Font.BOLD, 12));
            errorLabel.setForeground(Color.RED);
            errorLabel.setVisible(false);
            gbc.gridx = 0;
            gbc.gridy = 0;
            gbc.gridwidth = 2;
            add(errorLabel, gbc);

            JLabel instructionLabel = new JLabel("Enter a username and password to create an account.");
            instructionLabel.setFont(new Font("Arial", Font.BOLD, 14));
            instructionLabel.setForeground(new Color(70, 70, 70));
            gbc.gridy = 1;
            gbc.insets = new Insets(10, 10, 5, 10);
            add(instructionLabel, gbc);

            JLabel requirementLabel = new JLabel("Your password must be at least 6 characters.");
            requirementLabel.setFont(new Font("Arial", Font.BOLD, 14));
            requirementLabel.setForeground(new Color(70, 70, 70));
            gbc.gridy = 2;
            gbc.insets = new Insets(0, 10, 15, 10);
            add(requirementLabel, gbc);

            gbc.gridwidth = 1;
            gbc.insets = new Insets(5, 10, 5, 10);

            JLabel usernameLabel = new JLabel("Username:");
            usernameLabel.setFont(new Font("Arial", Font.BOLD, 14));
            usernameLabel.setForeground(new Color(70, 70, 70));
            gbc.gridx = 0;
            gbc.gridy = 3;
            gbc.anchor = GridBagConstraints.EAST;
            add(usernameLabel, gbc);

            usernameField = new JTextField(20);
            usernameField.setFont(new Font("Arial", Font.PLAIN, 12));
            gbc.gridx = 1;
            gbc.anchor = GridBagConstraints.WEST;
            add(usernameField, gbc);

            JLabel passwordLabel = new JLabel("Password:");
            passwordLabel.setFont(new Font("Arial", Font.BOLD, 14));
            passwordLabel.setForeground(new Color(70, 70, 70));
            gbc.gridx = 0;
            gbc.gridy = 4;
            gbc.anchor = GridBagConstraints.EAST;
            add(passwordLabel, gbc);

            passwordField = new JPasswordField(20);
            passwordField.setFont(new Font("Arial", Font.PLAIN, 12));
            gbc.gridx = 1;
            gbc.anchor = GridBagConstraints.WEST;
            add(passwordField, gbc);

            JLabel verifyLabel = new JLabel("Verify Password:");
            verifyLabel.setFont(new Font("Arial", Font.BOLD, 14));
            verifyLabel.setForeground(new Color(70, 70, 70));
            gbc.gridx = 0;
            gbc.gridy = 5;
            gbc.anchor = GridBagConstraints.EAST;
            add(verifyLabel, gbc);

            verifyPasswordField = new JPasswordField(20);
            verifyPasswordField.setFont(new Font("Arial", Font.PLAIN, 12));
            gbc.gridx = 1;
            gbc.anchor = GridBagConstraints.WEST;
            add(verifyPasswordField, gbc);

            JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
            buttonPanel.setBackground(new Color(230, 235, 245));

            JButton submitButton = new JButton("Submit");
            submitButton.setPreferredSize(new Dimension(110, 35));
            submitButton.setFont(new Font("Arial", Font.BOLD, 14));
            submitButton.setForeground(new Color(70, 70, 70));
            submitButton.addActionListener(e -> handleCreateAccount());

            JButton cancelButton = new JButton("Cancel");
            cancelButton.setPreferredSize(new Dimension(110, 35));
            cancelButton.setFont(new Font("Arial", Font.BOLD, 14));
            cancelButton.setForeground(new Color(70, 70, 70));
            cancelButton.addActionListener(e -> {
                clearFields();
                showAccountInfo();
            });

            buttonPanel.add(submitButton);
            buttonPanel.add(cancelButton);

            gbc.gridx = 0;
            gbc.gridy = 6;
            gbc.gridwidth = 2;
            gbc.insets = new Insets(15, 10, 10, 10);
            add(buttonPanel, gbc);
        }

        private void handleCreateAccount() {
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword());
            String verifyPassword = new String(verifyPasswordField.getPassword());

            if (username.isEmpty()) {
                showError("Username cannot be empty.");
                return;
            }

            if (username.length() < 6) {
                showError("Username must be at least 6 characters.");
                return;
            }

            if (userManager.userExists(username)) {
                showError("Username has already been selected.");
                return;
            }

            if (password.length() < 6) {
                showError("Password must be at least 6 characters.");
                return;
            }

            if (!password.equals(verifyPassword)) {
                showError("Passwords do not match.");
                return;
            }

            if (userManager.createUser(username, password)) {
                errorLabel.setVisible(false);
                clearFields();
                showStations();
            } else {
                showError("Error creating account. Please try again.");
            }
        }

        private void showError(String message) {
            errorLabel.setText(message);
            errorLabel.setVisible(true);
        }

        private void clearFields() {
            usernameField.setText("");
            passwordField.setText("");
            verifyPasswordField.setText("");
            errorLabel.setVisible(false);
        }
    }

    // Inner class: RadioStationsPanel
    private class RadioStationsPanel extends JPanel {
        private JPanel buttonPanel;
        private JScrollPane scrollPane;
        private JLabel statusLabel;
        private JButton bandButton;
        private boolean showingAM = true;
        private JavaStreaming audioPlayer;
        private String currentStation = "";

        public RadioStationsPanel() {
            setLayout(new BorderLayout(15, 15));
            setBackground(new Color(240, 240, 245));
            setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

            // Title
            JLabel titleLabel = new JLabel("Select A Station", SwingConstants.CENTER);
            titleLabel.setFont(new Font("Arial", Font.PLAIN, 24));
            titleLabel.setForeground(Color.BLACK);

            // Band toggle button - styled to match the image
            bandButton = new JButton("AM");
            bandButton.setPreferredSize(new Dimension(140, 45));
            bandButton.setFont(new Font("Arial", Font.BOLD, 20));
            bandButton.setForeground(new Color(80, 90, 120));
            bandButton.setBackground(Color.WHITE);
            bandButton.setFocusPainted(false);
            bandButton.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(120, 130, 160), 2, true),
                    BorderFactory.createEmptyBorder(5, 20, 5, 20)
            ));
            bandButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
            bandButton.addActionListener(e -> toggleBand());

            // Top panel with title and band button
            JPanel topPanel = new JPanel(new BorderLayout(10, 15));
            topPanel.setBackground(new Color(240, 240, 245));
            topPanel.add(titleLabel, BorderLayout.NORTH);

            JPanel bandPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
            bandPanel.setBackground(new Color(240, 240, 245));
            bandPanel.add(bandButton);
            topPanel.add(bandPanel, BorderLayout.CENTER);

            add(topPanel, BorderLayout.NORTH);

            // Station buttons panel with white background
            buttonPanel = new JPanel();
            buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
            buttonPanel.setBackground(Color.WHITE);
            buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

            // Scroll pane with black border (matching the image)
            scrollPane = new JScrollPane(buttonPanel);
            scrollPane.setPreferredSize(new Dimension(420, 400));
            scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
            scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
            scrollPane.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
            scrollPane.getViewport().setBackground(Color.WHITE);

            add(scrollPane, BorderLayout.CENTER);

            // Status label - matching the style
            statusLabel = new JLabel("No Station Selected", SwingConstants.CENTER);
            statusLabel.setFont(new Font("Arial", Font.PLAIN, 22));
            statusLabel.setForeground(Color.BLACK);

            // Configuration button - matching the style
            JButton configButton = new JButton("Configuration");
            configButton.setPreferredSize(new Dimension(180, 45));
            configButton.setFont(new Font("Arial", Font.PLAIN, 18));
            configButton.setForeground(Color.BLACK);
            configButton.setBackground(Color.WHITE);
            configButton.setFocusPainted(false);
            configButton.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(180, 180, 180), 1, true),
                    BorderFactory.createEmptyBorder(8, 20, 8, 20)
            ));
            configButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
            configButton.addActionListener(e -> showConfiguration());

            // Bottom panel
            JPanel bottomPanel = new JPanel(new BorderLayout(10, 15));
            bottomPanel.setBackground(new Color(240, 240, 245));
            bottomPanel.add(statusLabel, BorderLayout.NORTH);

            JPanel configPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
            configPanel.setBackground(new Color(240, 240, 245));
            configPanel.add(configButton);
            bottomPanel.add(configPanel, BorderLayout.CENTER);

            add(bottomPanel, BorderLayout.SOUTH);

            // Initialize
            audioPlayer = null;
            loadStations();
        }

        private void toggleBand() {
            showingAM = !showingAM;
            bandButton.setText(showingAM ? "AM" : "FM");
            stopCurrentStation();
            loadStations();
        }

        private void loadStations() {
            buttonPanel.removeAll();
            currentStation = "";
            statusLabel.setText("No Station Selected");

            List<RadioStation> stations = showingAM ?
                    stationManager.getAMStations() :
                    stationManager.getFMStations();

            for (RadioStation station : stations) {
                JButton stationButton = new JButton(station.getCallLetters());
                stationButton.setPreferredSize(new Dimension(130, 35));
                stationButton.setMaximumSize(new Dimension(130, 35));
                stationButton.setFont(new Font("Arial", Font.PLAIN, 14));
                stationButton.setAlignmentX(Component.CENTER_ALIGNMENT);
                stationButton.setFocusPainted(false);
                stationButton.addActionListener(e -> playStation(station));

                buttonPanel.add(Box.createRigidArea(new Dimension(0, 5)));
                buttonPanel.add(stationButton);
            }

            buttonPanel.revalidate();
            buttonPanel.repaint();
        }

        private void playStation(RadioStation station) {
            stopCurrentStation();

            String url = "http://playerservices.streamtheworld.com/api/livestream-redirect/" +
                    station.getCallLetters() + station.getBand() + ".mp3";

            try {
                audioPlayer = new JavaStreaming();
                audioPlayer.setURL(url);
                audioPlayer.play();
                currentStation = station.getCallLetters().toUpperCase() + " " + station.getBand();
                statusLabel.setText("Now Playing - " + currentStation);
            } catch (Exception ex) {
                statusLabel.setText("Error playing station");
                System.err.println("Error playing station: " + ex.getMessage());
            }
        }

        private void stopCurrentStation() {
            if (audioPlayer != null) {
                try {
                    audioPlayer.close();
                } catch (Exception ex) {
                    System.err.println("Error closing audio player: " + ex.getMessage());
                }
                audioPlayer = null;
            }
        }

        public void refreshStations() {
            loadStations();
        }
    }

    // Inner class: ConfigurationPanel
    private class ConfigurationPanel extends JPanel {
        private JTextField bandField;
        private JTextField callLettersField;
        private JTextField cityField;

        public ConfigurationPanel() {
            setLayout(new GridBagLayout());
            setBackground(Color.WHITE);

            GridBagConstraints gbc = new GridBagConstraints();
            gbc.insets = new Insets(10, 10, 10, 10);
            gbc.anchor = GridBagConstraints.WEST;

            JLabel bandLabel = new JLabel("Band");
            bandLabel.setFont(new Font("Arial", Font.BOLD, 16));
            gbc.gridx = 0;
            gbc.gridy = 0;
            add(bandLabel, gbc);

            bandField = new JTextField(20);
            bandField.setFont(new Font("Arial", Font.PLAIN, 14));
            gbc.gridx = 1;
            add(bandField, gbc);

            JLabel callLettersLabel = new JLabel("Call Letters");
            callLettersLabel.setFont(new Font("Arial", Font.BOLD, 16));
            gbc.gridx = 0;
            gbc.gridy = 1;
            add(callLettersLabel, gbc);

            callLettersField = new JTextField(20);
            callLettersField.setFont(new Font("Arial", Font.PLAIN, 14));
            gbc.gridx = 1;
            add(callLettersField, gbc);

            JLabel cityLabel = new JLabel("City");
            cityLabel.setFont(new Font("Arial", Font.BOLD, 16));
            gbc.gridx = 0;
            gbc.gridy = 2;
            add(cityLabel, gbc);

            cityField = new JTextField(20);
            cityField.setFont(new Font("Arial", Font.PLAIN, 14));
            gbc.gridx = 1;
            add(cityField, gbc);

            JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
            buttonPanel.setBackground(Color.WHITE);

            JButton submitButton = new JButton("Submit");
            submitButton.setPreferredSize(new Dimension(120, 40));
            submitButton.setFont(new Font("Arial", Font.BOLD, 14));
            submitButton.addActionListener(e -> handleSubmit());

            JButton channelsButton = new JButton("Channels");
            channelsButton.setPreferredSize(new Dimension(120, 40));
            channelsButton.setFont(new Font("Arial", Font.BOLD, 14));
            channelsButton.addActionListener(e -> showStations());

            buttonPanel.add(submitButton);
            buttonPanel.add(channelsButton);

            gbc.gridx = 0;
            gbc.gridy = 3;
            gbc.gridwidth = 2;
            gbc.anchor = GridBagConstraints.CENTER;
            gbc.insets = new Insets(30, 10, 10, 10);
            add(buttonPanel, gbc);
        }

        private void handleSubmit() {
            String band = bandField.getText().trim();
            String callLetters = callLettersField.getText().trim();
            String city = cityField.getText().trim();

            if (band.isEmpty() || callLetters.isEmpty() || city.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "All fields must be filled.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!band.equalsIgnoreCase("AM") && !band.equalsIgnoreCase("FM")) {
                JOptionPane.showMessageDialog(this,
                        "Band must be either AM or FM.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (stationManager.addStation(band.toUpperCase(), callLetters, city)) {
                JOptionPane.showMessageDialog(this,
                        "Station successfully added to the file.",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);

                bandField.setText("");
                callLettersField.setText("");
                cityField.setText("");
            } else {
                JOptionPane.showMessageDialog(this,
                        "Error adding station to the file.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}