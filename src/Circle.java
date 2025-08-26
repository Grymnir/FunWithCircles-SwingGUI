import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class Circle {

    int x, y, radius;
    Color color;

    //Konstruktorn för Circle objektet.
    public Circle(int x, int y, int radius, Color c) {
        this.x = x;
        this.y = y;
        this.radius = radius;
        this.color = c;
    }
    public boolean contains(int mx, int my) {
        int diameterX = mx - x;
        int diameterY = my - y;
        return diameterX * diameterX + diameterY * diameterY <= radius * radius;
    }

    //OnEdge metoden kollar om musen är på cirkelns edge
    public boolean onEdge(int mx, int my) {
        int diameterX = mx - x;
        int diameterY = my - y;
        int distSq = diameterX * diameterX + diameterY * diameterY;
        return Math.abs(distSq - radius * radius) < 400;
    }
}
