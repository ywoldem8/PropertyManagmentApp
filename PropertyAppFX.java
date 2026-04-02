
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class PropertyAppFX extends Application {

    private ManagmentCompany company;

    private TextField nameField;
    private TextField cityField;
    private TextField rentField;
    private TextField ownerField;

    private TextArea outputArea;

    @Override
    public void start(Stage stage) {

 
        Property[] props = new Property[5];
        company = new ManagmentCompany("My Company", "123-456-7890", props, 0);


        nameField = new TextField();
        cityField = new TextField();
        rentField = new TextField();
        ownerField = new TextField();


        Label nameLabel = new Label("Property Name:");
        Label cityLabel = new Label("City:");
        Label rentLabel = new Label("Rent:");
        Label ownerLabel = new Label("Owner:");


        GridPane grid = new GridPane();
        grid.setVgap(10);
        grid.setHgap(10);

        grid.add(nameLabel, 0, 0);
        grid.add(nameField, 1, 0);

        grid.add(cityLabel, 0, 1);
        grid.add(cityField, 1, 1);

        grid.add(rentLabel, 0, 2);
        grid.add(rentField, 1, 2);

        grid.add(ownerLabel, 0, 3);
        grid.add(ownerField, 1, 3);


        Button addButton = new Button("Add Property");
        Button showAllButton = new Button("Show All Properties");
        Button totalButton = new Button("Show Total Rent");

        HBox buttonBox = new HBox(10);
        buttonBox.getChildren().addAll(addButton, showAllButton, totalButton);

        outputArea = new TextArea();
        outputArea.setPrefHeight(200);
        outputArea.setEditable(false);

  
        addButton.setOnAction(e -> {

            String name = nameField.getText();
            String city = cityField.getText();
            String owner = ownerField.getText();
            String rentText = rentField.getText();

            if (!rentText.matches("\\d+(\\.\\d+)?")) {
                outputArea.setText("Error: Rent must be a valid number!");
                return;
            }

            double rent = Double.parseDouble(rentText);

            Property p = new Property(name, city, rent, owner);
            int result = company.addProperty(p);

            if (result == -1) {
                outputArea.setText("Error: Property array is full!");
            } else {
                outputArea.setText("Property added at index " + result + ".");
            }

            nameField.clear();
            cityField.clear();
            rentField.clear();
            ownerField.clear();
        });

       
        showAllButton.setOnAction(e -> {
            outputArea.setText(company.toString());
        });


        totalButton.setOnAction(e -> {
            double total = company.totalRent();
            outputArea.setText("Total Rent: $" + total);
        });

        
        VBox root = new VBox(15);
        root.setPadding(new Insets(15));
        root.getChildren().addAll(grid, buttonBox, outputArea);

        Scene scene = new Scene(root, 500, 400);

        stage.setTitle("Property Management");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}