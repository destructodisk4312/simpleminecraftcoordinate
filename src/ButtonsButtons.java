import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ButtonsButtons extends JFrame {

    private JTextField textField1;
    private JTextField textField2;
    private JLabel label1;
    private JLabel label2;
    private JButton button1;
    private JButton button2;
    private JLabel imageLabel;

    public ButtonsButtons() {
        // --- Basic Window Setup ---
        setTitle("Minecraft Coordinate Converter Example");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // --- North Panel: Image ---
        ImageIcon icon = new ImageIcon("images/example.png"); // path to your image
        imageLabel = new JLabel(icon);
        imageLabel.setHorizontalAlignment(JLabel.CENTER);
        add(imageLabel, BorderLayout.NORTH);

        // --- Center Panel: Text Fields and Labels ---
        JPanel centerPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        label1 = new JLabel("Overworld Coordinate:");
        label2 = new JLabel("Nether Coordinate:");
        textField1 = new JTextField();
        textField2 = new JTextField();

        centerPanel.add(label1);
        centerPanel.add(textField1);
        centerPanel.add(label2);
        centerPanel.add(textField2);
        add(centerPanel, BorderLayout.CENTER);

        // --- South Panel: Buttons ---
        JPanel buttonPanel = new JPanel(new FlowLayout());
        button1 = new JButton("Convert to Nether");
        button2 = new JButton("Clear");

        buttonPanel.add(button1);
        buttonPanel.add(button2);
        add(buttonPanel, BorderLayout.SOUTH);

        // --- Button Actions ---
        // Button 1: Convert overworld to nether coordinate (÷8)
        button1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    double overworld = Double.parseDouble(textField1.getText());
                    double nether = overworld / 8.0;
                    textField2.setText(String.format("%.2f", nether));
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(ButtonsButtons.this, "Please enter a valid number.");
                }
            }
        });

        // Button 2: Clear both fields
        button2.addActionListener(e -> {
            textField1.setText("");
            textField2.setText("");
        });

        // --- Final Setup ---
        setLocationRelativeTo(null); // center window on screen
        setVisible(true);
    }
}