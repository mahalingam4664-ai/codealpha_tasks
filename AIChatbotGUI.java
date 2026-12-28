package com.mycompany.aichatbotgui;


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AIChatbotGUI extends JFrame {

    JTextArea chatArea;
    JTextField inputField;
    JButton sendButton;

    // Rule-based NLP response
    String getResponse(String message) {

        String text = message.toLowerCase().trim();

        if (text.matches(".*\\b(hello|hi|hey)\\b.*")) {
            return "Hello! How can I help you today?";
        }
        else if (text.contains("your name") ||
                 text.contains("who are you")) {
            return "I am JavaBot, your AI chatbot assistant.";
        }
        else if (text.contains("java")) {
            return "Java is an object-oriented programming language.";
        }
        else if (text.contains("python")) {
            return "Python is a popular high-level programming language.";
        }
        else if (text.contains("college") ||
                 text.contains("university")) {
            return "I can help you with studies and programming questions.";
        }
        else if (text.contains("how are you")) {
            return "I am doing great! How can I assist you?";
        }
        else if (text.contains("thank")) {
            return "You're welcome! Happy to help.";
        }
        else if (text.contains("help")) {
            return "You can ask me about Java, Python, college, or greetings.";
        }
        else if (text.equals("bye") || text.equals("exit")) {
            return "Goodbye! Have a great day.";
        }
        else {
            return "Sorry, I don't understand. Please try another question.";
        }
    }

    // GUI constructor
    AIChatbotGUI() {

        setTitle("JavaBot - AI Chatbot");
        setSize(500, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main panel
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);

        // Heading
        JLabel heading = new JLabel("WELCOME TO JAVABOT", JLabel.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 22));
        heading.setForeground(Color.WHITE);
        heading.setOpaque(true);
        heading.setBackground(new Color(30, 80, 120));
        heading.setPreferredSize(new Dimension(500, 60));

        // Chat display area
        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setFont(new Font("Arial", Font.PLAIN, 15));
        chatArea.setLineWrap(true);
        chatArea.setWrapStyleWord(true);
        chatArea.setText("JavaBot: Hello! Welcome to JavaBot.\n"
                + "JavaBot: Type 'help' to get started.\n\n");

        JScrollPane scrollPane = new JScrollPane(chatArea);

        // Bottom input panel
        JPanel bottomPanel = new JPanel(new BorderLayout(10, 10));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        inputField = new JTextField();
        inputField.setFont(new Font("Arial", Font.PLAIN, 15));

        sendButton = new JButton("Send");
        sendButton.setBackground(new Color(30, 120, 180));
        sendButton.setForeground(Color.WHITE);
        sendButton.setFocusPainted(false);

        bottomPanel.add(inputField, BorderLayout.CENTER);
        bottomPanel.add(sendButton, BorderLayout.EAST);

        // Send button action
        sendButton.addActionListener(e -> sendMessage());

        // Enter key action
        inputField.addActionListener(e -> sendMessage());

        panel.add(heading, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        add(panel);

        setVisible(true);
    }

    // Send message
    void sendMessage() {

        String message = inputField.getText().trim();

        if (message.isEmpty()) {
            return;
        }

        chatArea.append("You: " + message + "\n");

        String response = getResponse(message);

        chatArea.append("JavaBot: " + response + "\n\n");

        inputField.setText("");

        if (message.equalsIgnoreCase("bye") ||
            message.equalsIgnoreCase("exit")) {
            sendButton.setEnabled(false);
            inputField.setEnabled(false);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AIChatbotGUI());
    }
}
