package presentation;

import javafx.scene.Node;
import javafx.scene.layout.StackPane;

public class ViewContainer extends StackPane{
     public void show(Node view) {
        getChildren().setAll(view);
    }
}
