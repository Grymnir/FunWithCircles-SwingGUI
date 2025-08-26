import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class CircleEditor extends JPanel {
    ArrayList<Circle> cirklar = new ArrayList<>();
    Color selectedColor = Color.RED;
    Circle selectedCircle = null;
    boolean resized = false;
    public int offsetX, offsetY;

    public CircleEditor() {
        setBackground(Color.white);

        //boolean checkCircle = null;
        //Mouselistener gör flera saker, till exempel så går den till Circle.onEdge metoden
        //och kollar om användaren har placerat muspekaren på en cirkels kant och drar den, då ändras storleken.
        addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent e) {
                for (int i = cirklar.size() - 1; i >= 0; i--) {
                    Circle c = cirklar.get(i);
                    if (c.onEdge(e.getX(), e.getY())) {
                        selectedCircle = c;
                        resized = true;
                        // Flytta den valda cirkeln till slutet av listan så att den överlappar senaste skapad cirkel
                        cirklar.remove(selectedCircle);
                        cirklar.add(selectedCircle);
                        return;
                    } else if (c.contains(e.getX(), e.getY())) {
                        selectedCircle = c;
                        resized = false;
                        offsetX = e.getX() - c.x;
                        offsetY = e.getY() - c.y;
                        // Flytta den valda cirkeln till slutet av listan så att den överlappar senaste skapad cirkel
                        cirklar.remove(selectedCircle);
                        cirklar.add(selectedCircle);
                        return;
                    }


                }
                // Om vi klickar på en tom plats, skapas en ny cirkel
                cirklar.add(new Circle(e.getX(), e.getY(), 30, selectedColor));
                repaint();
            }
        });

        //Metoden kollar om musen rörs när man har valt ett objekt eller en cirkel.
        addMouseMotionListener(new MouseMotionAdapter() {
            public void mouseDragged(MouseEvent e) {
                if (selectedCircle != null) {
                    //Kontrollerar om en cirkel är vald med en Boolean
                    if (resized) {
                        // Om cirkelns position håller på att förändras genom att ändra storlek
                        int dx = e.getX() - selectedCircle.x;
                        int dy = e.getY() - selectedCircle.y;
                        selectedCircle.radius = (int) Math.sqrt(dx * dx + dy * dy);
                    } else {
                        // Om vi flyttar cirkeln istället för att ändra storlek
                        // Uppdaterar cirkelns position baserat på musens rörelse
                        selectedCircle.x = e.getX() - offsetX;
                        selectedCircle.y = e.getY() - offsetY;
                    }
                    repaint();
                }
            }
        });
    }

    //Ritar ut grafiken så att man ser alla cirklar och den färg man valt. Det är for loopen som ritar ut
    //alla cirklar och ger dem dess färg.
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (Circle c : cirklar) {
            g.setColor(c.color);
            g.fillOval(c.x - c.radius, c.y - c.radius, c.radius * 2, c.radius * 2);
            g.setColor(Color.BLACK);
            g.drawOval(c.x - c.radius, c.y - c.radius, c.radius * 2, c.radius * 2);
        }
    }
}
