package com.donation.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.FileChooser;

import java.io.File;

public class DonateClothes {

    public VBox getView() {

        VBox page = new VBox(20);

        page.setPadding(new Insets(35));

        page.setStyle(
                "-fx-background-color: #F7F8FC;"
        );

        // =========================
        // TITLE
        // =========================

        Label title = new Label("Donate Clothes");

        title.setStyle(
                "-fx-font-size: 30px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #202124;"
        );

        Label subtitle = new Label(
                "Donate clothes to people who need them"
        );

        subtitle.setStyle(
                "-fx-font-size: 15px;" +
                "-fx-text-fill: #777777;"
        );


        // =========================
        // CARD
        // =========================

        VBox card = new VBox(18);

        card.setPadding(new Insets(25));

        card.setStyle(
                "-fx-background-color: white;" +
                "-fx-background-radius: 15;" +
                "-fx-border-color: #E5E7EB;" +
                "-fx-border-radius: 15;"
        );


        // =========================
        // CLOTH IMAGE
        // =========================

        Label photoLabel =
                new Label("Clothes Photo");

        photoLabel.setStyle(
                "-fx-font-weight: bold;" +
                "-fx-font-size: 15px;"
        );

        Button uploadButton =
                new Button("📷  Upload Clothes Photo");

        uploadButton.setStyle(
                "-fx-background-color: #EEEEF5;" +
                "-fx-text-fill: #302A6B;" +
                "-fx-font-size: 14px;" +
                "-fx-padding: 12 20;" +
                "-fx-background-radius: 8;" +
                "-fx-cursor: hand;"
        );

        Label imageName =
                new Label("No image selected");

        imageName.setStyle(
                "-fx-text-fill: #777777;"
        );

        HBox imageBox =
                new HBox(
                        15,
                        uploadButton,
                        imageName
                );

        imageBox.setAlignment(
                Pos.CENTER_LEFT
        );


        uploadButton.setOnAction(e -> {

            FileChooser chooser =
                    new FileChooser();

            chooser.setTitle(
                    "Select Clothes Image"
            );

            chooser.getExtensionFilters().add(
                    new FileChooser.ExtensionFilter(
                            "Image Files",
                            "*.png",
                            "*.jpg",
                            "*.jpeg"
                    )
            );

            File file =
                    chooser.showOpenDialog(null);

            if (file != null) {

                imageName.setText(
                        file.getName()
                );
            }
        });


        // =========================
        // CLOTH TYPE
        // =========================

        Label typeLabel =
                new Label("Clothes Type");

        ComboBox<String> type =
                new ComboBox<>();

        type.getItems().addAll(
                "Shirts",
                "T-Shirts",
                "Pants",
                "Jeans",
                "Jackets",
                "Sarees",
                "Kids Clothes",
                "Shoes",
                "Blankets",
                "Other"
        );

        type.setPromptText(
                "Select clothes type"
        );

        type.setPrefHeight(40);

        type.setMaxWidth(
                Double.MAX_VALUE
        );


        // =========================
        // QUANTITY
        // =========================

        Label quantityLabel =
                new Label("Quantity");

        TextField quantity =
                new TextField();

        quantity.setPromptText(
                "Example: 10 pieces"
        );

        quantity.setPrefHeight(40);


        // =========================
        // SIZE
        // =========================

        Label sizeLabel =
                new Label("Size");

        ComboBox<String> size =
                new ComboBox<>();

        size.getItems().addAll(
                "Small (S)",
                "Medium (M)",
                "Large (L)",
                "Extra Large (XL)",
                "XXL",
                "Mixed Sizes",
                "Not Applicable"
        );

        size.setPromptText(
                "Select size"
        );

        size.setPrefHeight(40);

        size.setMaxWidth(
                Double.MAX_VALUE
        );


        // =========================
        // CONDITION
        // =========================

        Label conditionLabel =
                new Label("Clothes Condition");

        ComboBox<String> condition =
                new ComboBox<>();

        condition.getItems().addAll(
                "New",
                "Like New",
                "Good",
                "Used - Good Condition"
        );

        condition.setPromptText(
                "Select condition"
        );

        condition.setPrefHeight(40);

        condition.setMaxWidth(
                Double.MAX_VALUE
        );


        // =========================
        // PICKUP LOCATION
        // =========================

        Label locationLabel =
                new Label("Pickup Location");

        TextField location =
                new TextField();

        location.setPromptText(
                "Enter pickup location"
        );

        location.setPrefHeight(40);


        // =========================
        // DESCRIPTION
        // =========================

        Label descriptionLabel =
                new Label("Description");

        TextArea description =
                new TextArea();

        description.setPromptText(
                "Describe the clothes..."
        );

        description.setPrefRowCount(4);

        description.setWrapText(true);


        // =========================
        // GRID
        // =========================

        GridPane grid =
                new GridPane();

        grid.setHgap(20);
        grid.setVgap(8);

        ColumnConstraints col1 =
                new ColumnConstraints();

        col1.setPercentWidth(50);

        ColumnConstraints col2 =
                new ColumnConstraints();

        col2.setPercentWidth(50);

        grid.getColumnConstraints().addAll(
                col1,
                col2
        );


        grid.add(typeLabel, 0, 0);
        grid.add(type, 0, 1);

        grid.add(quantityLabel, 1, 0);
        grid.add(quantity, 1, 1);

        grid.add(sizeLabel, 0, 2);
        grid.add(size, 0, 3);

        grid.add(conditionLabel, 1, 2);
        grid.add(condition, 1, 3);

        grid.add(locationLabel, 0, 4);
        grid.add(location, 0, 5);

        grid.add(descriptionLabel, 1, 4);
        grid.add(description, 1, 5);


        // =========================
        // POST BUTTON
        // =========================

        Button postButton =
                new Button("👕  Post Clothes Donation");

        postButton.setStyle(
                "-fx-background-color: #302A6B;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 15px;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 12 25;" +
                "-fx-background-radius: 8;" +
                "-fx-cursor: hand;"
        );


        Button clearButton =
                new Button("Clear");

        clearButton.setStyle(
                "-fx-background-color: #EEEEEE;" +
                "-fx-text-fill: #333333;" +
                "-fx-font-size: 14px;" +
                "-fx-padding: 12 25;" +
                "-fx-background-radius: 8;"
        );


        // =========================
        // POST ACTION
        // =========================

        postButton.setOnAction(e -> {

            if (type.getValue() == null
                    || quantity.getText().isEmpty()
                    || size.getValue() == null
                    || condition.getValue() == null
                    || location.getText().isEmpty()) {

                Alert alert =
                        new Alert(Alert.AlertType.WARNING);

                alert.setTitle(
                        "Missing Information"
                );

                alert.setHeaderText(
                        "Please complete the donation form"
                );

                alert.setContentText(
                        "Please fill all required fields."
                );

                alert.showAndWait();

                return;
            }


            Alert alert =
                    new Alert(Alert.AlertType.INFORMATION);

            alert.setTitle(
                    "Donation Posted"
            );

            alert.setHeaderText(
                    "Clothes Donation Posted Successfully!"
            );

            alert.setContentText(
                    "Your clothes donation has been sent to nearby NGOs.\n\n"
                    + "Type: " + type.getValue() + "\n"
                    + "Quantity: " + quantity.getText()
            );

            alert.showAndWait();


            // Clear form

            type.setValue(null);
            quantity.clear();
            size.setValue(null);
            condition.setValue(null);
            location.clear();
            description.clear();

            imageName.setText(
                    "No image selected"
            );
        });


        // =========================
        // CLEAR ACTION
        // =========================

        clearButton.setOnAction(e -> {

            type.setValue(null);
            quantity.clear();
            size.setValue(null);
            condition.setValue(null);
            location.clear();
            description.clear();

            imageName.setText(
                    "No image selected"
            );
        });


        HBox buttons =
                new HBox(
                        15,
                        postButton,
                        clearButton
                );

        buttons.setAlignment(
                Pos.CENTER_LEFT
        );


        // =========================
        // ADD TO CARD
        // =========================

        card.getChildren().addAll(
                photoLabel,
                imageBox,
                grid,
                buttons
        );


        page.getChildren().addAll(
                title,
                subtitle,
                card
        );

        return page;
    }
}