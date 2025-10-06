package lab5_massimo;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;

/**
 *
 * @author 2369824
 */
public class Lab5_Massimo extends Application {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        ListView<String> bagListView = new ListView<>();
        bagListView.getItems().addAll(
                "Full Decorative",
                "Beaded",
                "Pirate Design",
                "Fringed",
                "Leather",
                "Plain"
        );
        bagListView.setPrefSize(150, 120);

        Label bagLabel = new Label("Select Bag Style:");
        VBox bagBox = new VBox(5, bagLabel, bagListView);

        ComboBox<Integer> quantityComboBox = new ComboBox<>();
        for (int i = 1; i <= 10; i++) {
            quantityComboBox.getItems().add(i);
        }
        quantityComboBox.setPrefWidth(60);

        Label quantityLabel = new Label("Select Quantity:");
        VBox quantityBox = new VBox(5, quantityLabel, quantityComboBox);

        RadioButton small = new RadioButton("Small");
        RadioButton medium = new RadioButton("Medium");
        RadioButton large = new RadioButton("Large");

        ToggleGroup sizeGroup = new ToggleGroup();
        small.setToggleGroup(sizeGroup);
        medium.setToggleGroup(sizeGroup);
        large.setToggleGroup(sizeGroup);

        VBox sizeBox = new VBox(5, new Label("Select Size:"), small, medium, large);

        Button orderButton = new Button("Place Order");
        Button clearButton = new Button("Clear Selections");

        HBox buttonBox = new HBox(10, orderButton, clearButton);
        buttonBox.setAlignment(Pos.CENTER_RIGHT);

        Label resultLabel = new Label();
        resultLabel.setWrapText(true);

        HBox topBox = new HBox(30, bagBox, quantityBox, sizeBox);
        topBox.setPadding(new Insets(20));

        VBox root = new VBox(15, topBox, buttonBox, resultLabel);
        root.setPadding(new Insets(20));
        root.setPrefWidth(500);

        orderButton.setOnAction(e -> {
            String selectedBag = bagListView.getSelectionModel().getSelectedItem();
            Integer quantity = quantityComboBox.getValue();
            RadioButton selectedSize = (RadioButton) sizeGroup.getSelectedToggle();

            if (selectedBag == null || quantity == null || selectedSize == null) {
                resultLabel.setText("️ Please select bag style, quantity, and size.");
            } else {
                String bagText = quantity > 1 ? "Bags" : "Bag";
                resultLabel.setText("You ordered " + quantity + " " + selectedSize.getText() + " " + selectedBag + " " + bagText + ".");
            }
        });

        clearButton.setOnAction(e -> {
            bagListView.getSelectionModel().clearSelection();
            quantityComboBox.getSelectionModel().clearSelection();
            sizeGroup.selectToggle(null);
            resultLabel.setText("");
        });

        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.setTitle("Bag Order Form");
        stage.setResizable(false);
        stage.show();
    }

}
