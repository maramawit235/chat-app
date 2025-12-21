import java.awt.*;
import java.io.*;
import java.net.Socket;
import javax.swing.*;

public class ChatClientGUI {

    private Socket socket;
    private BufferedReader reader;
    private PrintWriter writer;

    private JFrame frame;
    private JTextArea chatArea;
    private JTextField messageField;
    private JTextField nameField;

    public ChatClientGUI() {
        setupGUI();
        connectToServer();
    }

    private void setupGUI() {
        frame = new JFrame("Light TCP Chat App");
        frame.setSize(500, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // Header (light blue)
        JLabel header = new JLabel(" TCP Chat Application", JLabel.CENTER);
        header.setOpaque(true);
        header.setBackground(new Color(173, 216, 230)); // light blue
        header.setFont(new Font("Arial", Font.BOLD, 18));
        frame.add(header, BorderLayout.NORTH);

        // Chat area (light gray background)
        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setFont(new Font("Arial", Font.PLAIN, 14));
        chatArea.setBackground(new Color(245, 245, 245)); // light gray
        chatArea.setLineWrap(true);
        chatArea.setWrapStyleWord(true);

        frame.add(new JScrollPane(chatArea), BorderLayout.CENTER);

        // Bottom panel
        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setBackground(new Color(240, 240, 240)); // light gray

        nameField = new JTextField("User");
        nameField.setPreferredSize(new Dimension(80, 30));
        nameField.setBackground(Color.WHITE); // explicitly set white background

        messageField = new JTextField();
        messageField.setBackground(Color.WHITE); // white background for typing area

        JButton sendBtn = new JButton("Send");
        sendBtn.setBackground(new Color(135, 206, 235)); // sky blue

        bottom.add(nameField, BorderLayout.WEST);
        bottom.add(messageField, BorderLayout.CENTER);
        bottom.add(sendBtn, BorderLayout.EAST);

        frame.add(bottom, BorderLayout.SOUTH);

        // Action listeners
        sendBtn.addActionListener(e -> sendMessage());
        messageField.addActionListener(e -> sendMessage());

        frame.setVisible(true);
    }

    private void connectToServer() {
        try {
            socket = new Socket("localhost", 1234);
            reader = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));
            writer = new PrintWriter(socket.getOutputStream(), true);

            // Thread to read server messages
            new Thread(() -> {
                try {
                    String msg;
                    while ((msg = reader.readLine()) != null) {
                        chatArea.append(msg + "\n");
                        chatArea.setCaretPosition(chatArea.getDocument().getLength()); // auto-scroll
                    }
                } catch (IOException e) {
                    chatArea.append("Connection closed\n");
                }
            }).start();

        } catch (IOException e) {
            JOptionPane.showMessageDialog(frame,
                    "Unable to connect to server");
        }
    }

    private void sendMessage() {
        String name = nameField.getText().trim();
        String msg = messageField.getText().trim();

        if (!msg.isEmpty()) {
            writer.println(name + ": " + msg);
            messageField.setText("");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ChatClientGUI::new);
    }
}
