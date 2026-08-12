package com.donation.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.FileChooser;
import java.io.File;

public class DonateFood {

    public VBox getView() {

        // ===== TITLE =====
        Label title = new Label("Donate Food");
        title.setStyle(
                "-fx-font-size: 32px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #202124;"
        );

        Label subtitle = new Label(
                "Add food details and upload food image"
        );
        subtitle.setStyle(
                "-fx-font-size: 16px;" +
                "-fx-text-fill: #777;"
        );

        // ===== FOOD NAME =====
        Label foodNameLabel = new Label("Food Name");
        TextField foodName = new TextField();
        foodName.setPromptText("e.g. Vegetable Biryani");
        foodName.setPrefHeight(40);

        // ===== CATEGORY =====
        Label categoryLabel = new Label("Food Category");

        ComboBox<String> category = new ComboBox<>();
        category.getItems().addAll(
                "Cooked Food",
                "Packaged Food",
                "Fruits",
                "Vegetables",
                "Bakery",
                "Other"
        );
        category.setPromptText("Select category");
        category.setPrefHeight(40);
        category.setMaxWidth(Double.MAX_VALUE);

        // ===== QUANTITY =====
        Label quantityLabel = new Label("Quantity");

        TextField quantity = new TextField();
        quantity.setPromptText("e.g. 10 plates");
        quantity.setPrefHeight(40);

        // ===== EXPIRY =====
        Label expiryLabel = new Label("Expiry Date");

        DatePicker expiryDate = new DatePicker();
        expiryDate.setPromptText("Select expiry date");
        expiryDate.setPrefHeight(40);
        expiryDate.setMaxWidth(Double.MAX_VALUE);

        // ===== LOCATION =====
        Label locationLabel = new Label("Pickup Location");

        TextField location = new TextField();
        location.setPromptText("Enter pickup location");
        location.setPrefHeight(40);

        // ===== DESCRIPTION =====
        Label descriptionLabel = new Label("Food Description");

        TextArea description = new TextArea();
        description.setPromptText(
                "Describe the food, preparation time, etc."
        );
        description.setPrefRowCount(4);
        description.setWrapText(true);

        // ===== IMAGE UPLOAD =====
        Label imageLabel = new Label("Food Image");

        Label selectedImage = new Label("No image selected");
        selectedImage.setStyle(
                "-fx-text-fill: #777;" +
                "-fx-font-size: 13px;"
        );

        Button uploadButton = new Button("📷  Upload Image");

        uploadButton.setStyle(
                "-fx-background-color: #eeeeee;" +
                "-fx-text-fill: #333;" +
                "-fx-font-size: 14px;" +
                "-fx-padding: 10 18;"
        );

        uploadButton.setOnAction(e -> {

            FileChooser fileChooser = new FileChooser();

            fileChooser.setTitle("Select Food Image");

            fileChooser.getExtensionFilters().add(
                    new FileChooser.ExtensionFilter(
                            "Image Files",
                            "*.png",
                            "*.jpg",
                            "*.jpeg"
                    )
            );

            File file = fileChooser.showOpenDialog(null);

            if (file != null) {
                selectedImage.setText(file.getName());
            }
        });

        HBox imageBox = new HBox(
                15,
                uploadButton,
                selectedImage
        );

        imageBox.setAlignment(Pos.CENTER_LEFT);

        // ===== BUTTONS =====
        Button donateButton = new Button("🍲  Donate Food");
  
        donateButton.setStyle(
                "-fx-background-color: #302b63;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 15px;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 12 25;" +
                "-fx-background-radius: 6;"
        );

        Button clearButton = new Button("Clear");

        clearButton.setStyle(
                "-fx-background-color: #eeeeee;" +
                "-fx-text-fill: #333;" +
                "-fx-font-size: 15px;" +
                "-fx-padding: 12 25;" +
                "-fx-background-radius: 6;"
        );

        // ===== CLEAR ACTION =====
        clearButton.setOnAction(e -> {

            foodName.clear();
            category.setValue(null);
            quantity.clear();
            expiryDate.setValue(null);
            location.clear();
            description.clear();

            selectedImage.setText("No image selected");
        });

        // ===== DONATE ACTION =====
        donateButton.setOnAction(e -> {

            if (foodName.getText().isEmpty()
                    || category.getValue() == null
                    || quantity.getText().isEmpty()
                    || expiryDate.getValue() == null
                    || location.getText().isEmpty()) {

                Alert alert = new Alert(
                        Alert.AlertType.WARNING
                );

                alert.setTitle("Missing Information");
                alert.setHeaderText(null);
                alert.setContentText(
                        "Please fill all required fields."
                );

                alert.showAndWait();

            } else {

                Alert alert = new Alert(
                        Alert.AlertType.INFORMATION
                );

                alert.setTitle("Donation Successful");
                alert.setHeaderText("Food Donation Submitted");
                alert.setContentText(
                        "Thank you for donating " +
                        foodName.getText() + "!"
                );

                alert.showAndWait();
            }
        });

        HBox buttons = new HBox(
                15,
                donateButton,
                clearButton
        );

        buttons.setAlignment(Pos.CENTER_LEFT);

        // ===== FORM =====

        GridPane form = new GridPane();

        form.setHgap(25);
        form.setVgap(10);

        form.add(foodNameLabel, 0, 0);
        form.add(foodName, 0, 1);

        form.add(categoryLabel, 1, 0);
        form.add(category, 1, 1);

        form.add(quantityLabel, 0, 2);
        form.add(quantity, 0, 3);

        form.add(expiryLabel, 1, 2);
        form.add(expiryDate, 1, 3);

        form.add(locationLabel, 0, 4);
        form.add(location, 0, 5);

        form.add(descriptionLabel, 1, 4);
        form.add(description, 1, 5);

        form.add(imageLabel, 0, 6);
        form.add(imageBox, 0, 7);

        ColumnConstraints column1 = new ColumnConstraints();
        column1.setPercentWidth(50);

        ColumnConstraints column2 = new ColumnConstraints();
        column2.setPercentWidth(50);

        form.getColumnConstraints().addAll(
                column1,
                column2
        );

        // ===== MAIN CONTENT =====

        VBox content = new VBox(
                8,
                title,
                subtitle,
                form,
                buttons
        );

        content.setPadding(
                new Insets(50, 50, 50, 50)
        );

        content.setSpacing(10);

        VBox.setMargin(form, new Insets(25, 0, 15, 0));

        content.setStyle(
                "-fx-background-color: #f7f8fc;"
        );

        return content;
    }
}