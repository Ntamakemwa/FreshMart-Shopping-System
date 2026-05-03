package org.example.shoppingsystem.ui;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class CartCanvas extends Canvas {

    public CartCanvas() {
        super(320, 280);
        draw();
    }

    private void draw() {
        GraphicsContext gc = getGraphicsContext2D();

        gc.setStroke(Color.rgb(30, 30, 30));
        gc.setLineWidth(7);

        // Handle horizontal
        gc.strokeLine(30, 70, 90, 70);
        // Handle diagonal down
        gc.strokeLine(90, 70, 110, 120);

        // Cart body
        gc.strokeRect(110, 120, 180, 110);

        // Grid horizontal
        gc.setLineWidth(3);
        gc.strokeLine(110, 156, 290, 156);
        gc.strokeLine(110, 193, 290, 193);

        // Grid vertical
        gc.strokeLine(155, 120, 155, 230);
        gc.strokeLine(200, 120, 200, 230);
        gc.strokeLine(245, 120, 245, 230);

        // Bottom bar
        gc.setLineWidth(7);
        gc.strokeLine(110, 230, 290, 230);

        // Left leg
        gc.strokeLine(130, 230, 120, 255);
        // Right leg
        gc.strokeLine(270, 230, 280, 255);

        // Left wheel
        gc.setFill(Color.rgb(30, 30, 30));
        gc.fillOval(104, 255, 32, 32);
        gc.setFill(Color.rgb(200, 200, 200));
        gc.fillOval(112, 263, 16, 16);

        // right wheel
        gc.setFill(Color.rgb(30, 30, 30));
        gc.fillOval(264, 255, 32, 32);
        gc.setFill(Color.rgb(200, 200, 200));
        gc.fillOval(272, 263, 16, 16);
    }
}