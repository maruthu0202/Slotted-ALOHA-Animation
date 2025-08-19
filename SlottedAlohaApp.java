import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SlottedAlohaApp extends JFrame {
    public SlottedAlohaApp() {
        setTitle("Slotted ALOHA Demo - Home");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        // Title
        JLabel title = new JLabel("Slotted ALOHA", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 26));
        panel.add(title, BorderLayout.NORTH);

        // Definition points
        JTextArea definition = new JTextArea();
        definition.setEditable(false);
        definition.setFont(new Font("Arial", Font.PLAIN, 16));
        definition.setText(
            "Definition:\n" +
            "• Slotted ALOHA is a random access protocol.\n" +
            "• Time is divided into equal slots (t1, t2, t3 ...).\n" +
            "• Stations transmit only at the beginning of a slot.\n" +
            "• If two or more stations transmit in the same slot → Collision.\n" +
            "• If only one transmits in a slot → Successful transmission.\n"
        );
        panel.add(definition, BorderLayout.CENTER);

        // Showcase button
        JButton showcaseBtn = new JButton("Showcase Animation");
        showcaseBtn.setFont(new Font("Arial", Font.BOLD, 18));
        showcaseBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Open the animation page
                new SlottedAlohaMovingAnimation().setVisible(true);
            }
        });

        JPanel btnPanel = new JPanel();
        btnPanel.add(showcaseBtn);
        panel.add(btnPanel, BorderLayout.SOUTH);

        add(panel);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SlottedAlohaApp().setVisible(true));
    }
}
