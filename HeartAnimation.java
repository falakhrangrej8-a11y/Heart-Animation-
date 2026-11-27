import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.geom.Ellipse2D;
import java.util.ArrayList;
import java.util.List;

public class HeartAnimation extends JFrame {

    private int step = 0;
    private final int totalSteps = 200;
    private List<Point> heartPoints = new ArrayList<>();
    private List<int[]> structuredConnections = new ArrayList<>();

    public HeartAnimation() {
        setTitle("Structured Spider Web Heart");
        setSize(600, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        generateHeartPoints();
        generateStructuredConnections();

        Timer timer = new Timer(25, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (step < totalSteps) {
                    step++;
                    repaint();
                }
            }
        });
        timer.start();
    }

    private void generateHeartPoints() {
        int centerX = 300;
        int centerY = 300;

        for (double t = 0; t < 2 * Math.PI; t += 0.05) {
            double x = 16 * Math.pow(Math.sin(t), 3);
            double y = 13 * Math.cos(t) - 5 * Math.cos(2*t) - 2 * Math.cos(3*t) - Math.cos(4*t);

            int scaledX = (int)(centerX + x * 15);
            int scaledY = (int)(centerY - y * 15);
            heartPoints.add(new Point(scaledX, scaledY));
        }
    }

    private void generateStructuredConnections() {
        int n = heartPoints.size();

        // Radial connections: from center to points
        Point center = new Point(300, 300);
        for (int i = 0; i < n; i += 4) {
            structuredConnections.add(new int[]{-1, i});  // -1 means connect to center
        }

        // Sequential perimeter connections
        for (int i = 0; i < n; i++) {
            structuredConnections.add(new int[]{i, (i + 1) % n});
        }

        // Cross connections for web structure
        for (int i = 0; i < n; i++) {
            int j = (i + n/2) % n;
            structuredConnections.add(new int[]{i, j});
        }
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Black background
        g2.setColor(Color.BLACK);
        g2.fillRect(0, 0, getWidth(), getHeight());

        g2.setStroke(new BasicStroke(1));

        int connectionsToDraw = (int)(structuredConnections.size() * ((double) step / totalSteps));

        // Draw structured web connections
        g2.setColor(new Color(255, 255, 255, 180));

        Point center = new Point(300, 300);

        for (int i = 0; i < connectionsToDraw; i++) {
            int[] conn = structuredConnections.get(i);
            Point p1 = (conn[0] == -1) ? center : heartPoints.get(conn[0]);
            Point p2 = heartPoints.get(conn[1]);
            g2.drawLine(p1.x, p1.y, p2.x, p2.y);
        }

        // Draw glowing points
        for (Point p : heartPoints) {
            g2.setColor(new Color(255, 255, 255, 200));
            g2.fill(new Ellipse2D.Double(p.x - 2, p.y - 2, 4, 4));
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new HeartAnimation().setVisible(true);
        });
    }
}
