import javax.swing.*;
import java.awt.*;
import java.util.*;
import javax.swing.Timer;
public class SlottedAlohaMovingAnimation extends JFrame {

    public SlottedAlohaMovingAnimation() {
        setTitle("Slotted ALOHA Animation");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        add(new AnimationPanel());
    }

    // Inner panel for drawing
    static class AnimationPanel extends JPanel {
        private static final int SLOT_WIDTH = 140;
        private static final int SLOT_HEIGHT = 60;
        private static final int NUM_SLOTS = 5;
        private static final int NUM_STATIONS = 5;

        private java.util.List<FramePacket> frames = new ArrayList<>();
        private Set<Integer> collisions = new HashSet<>();
        private int animationStep = 0;

        public AnimationPanel() {
            // Example transmissions
            addFrame(0, 0, "F1.1");   // Slot 1 (success)
            addFrame(1, 1, "F2.1");   // Slot 2 (collision)
            addFrame(4, 1, "F5.1");
            addFrame(2, 2, "F3.1");   // Slot 3 (success)
            addFrame(3, 3, "F4.1");   // Slot 4 (success)
            addFrame(0, 4, "F1.2");   // Slot 5 (collision)
            addFrame(2, 4, "F3.2");

            detectCollisions();

            Timer timer = new Timer(40, e -> {
                animationStep++;
                repaint();
            });
            timer.start();
        }

        private void addFrame(int station, int slot, String label) {
            int startX = 20;
            int startY = 80 + station * 100;
            int targetX = 150 + slot * SLOT_WIDTH;
            int targetY = 80 + station * 100;
            frames.add(new FramePacket(startX, startY, targetX, targetY, label, slot));
        }

        private void detectCollisions() {
            for (int col = 0; col < NUM_SLOTS; col++) {
                int count = 0;
                for (FramePacket f : frames) {
                    if (f.slot == col) count++;
                }
                if (count > 1) collisions.add(col);
            }
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            setBackground(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 14));

            // Station labels
            for (int row = 0; row < NUM_STATIONS; row++) {
                g.drawString("Station " + (row + 1), 20, (row + 1) * 100 - 30);
            }

            // Time slots
            for (int col = 0; col < NUM_SLOTS; col++) {
                int x = 150 + col * SLOT_WIDTH;

                g.setColor(Color.LIGHT_GRAY);
                g.drawRect(x, 50, SLOT_WIDTH, NUM_STATIONS * 100 - 50);

                g.setColor(Color.BLACK);
                g.drawString("t" + (col + 1), x + SLOT_WIDTH / 2 - 10, 30);
            }

            // Frames
            for (FramePacket f : frames) {
                int progress = Math.min(animationStep * 5, f.targetX - f.startX);
                int currentX = f.startX + progress;
                int currentY = f.startY;

                if (progress >= (f.targetX - f.startX)) {
                    if (collisions.contains(f.slot)) {
                        g.setColor(Color.RED);
                        g.fillRect(f.targetX, f.targetY, SLOT_WIDTH - 10, SLOT_HEIGHT);
                        g.setColor(Color.WHITE);
                        g.drawString("Collision!", f.targetX + 10, f.targetY + 35);
                    } else {
                        g.setColor(new Color(100, 200, 255));
                        g.fillRect(f.targetX, f.targetY, SLOT_WIDTH - 10, SLOT_HEIGHT);
                        g.setColor(Color.BLACK);
                        g.drawString(f.label, f.targetX + 10, f.targetY + 35);
                    }
                } else {
                    g.setColor(new Color(0, 150, 0));
                    g.fillRect(currentX, currentY, SLOT_WIDTH - 20, SLOT_HEIGHT - 20);
                    g.setColor(Color.WHITE);
                    g.drawString(f.label, currentX + 10, currentY + 25);
                }
            }
        }

        private static class FramePacket {
            int startX, startY, targetX, targetY;
            String label;
            int slot;

            FramePacket(int sx, int sy, int tx, int ty, String lbl, int slot) {
                this.startX = sx;
                this.startY = sy;
                this.targetX = tx;
                this.targetY = ty;
                this.label = lbl;
                this.slot = slot;
            }
        }
    }
}
