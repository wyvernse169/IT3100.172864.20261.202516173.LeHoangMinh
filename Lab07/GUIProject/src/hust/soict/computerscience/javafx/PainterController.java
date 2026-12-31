package hust.soict.computerscience.javafx;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.RadioButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class PainterController {

    @FXML
    private Pane drawingAreaPane;

    @FXML
    private RadioButton penRadio;

    @FXML
    private RadioButton eraserRadio;

    @FXML
    void clearButtonPressed(ActionEvent event) {
        drawingAreaPane.getChildren().clear();
    }

    @FXML
    void drawingAreaMouseDragged(MouseEvent event) {
        if (event.getX() < 0 || event.getY() < 0
                || event.getX() > drawingAreaPane.getWidth()
                || event.getY() > drawingAreaPane.getHeight()) {
            return;
        }
        Color inkColor = eraserRadio.isSelected() ? Color.WHITE : Color.BLACK;
        double radius = eraserRadio.isSelected() ? 8.0 : 4.0;
        Circle newCircle = new Circle(event.getX(), event.getY(), radius, inkColor);
        drawingAreaPane.getChildren().add(newCircle);
    }
}