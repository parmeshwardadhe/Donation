package com.donation.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class SmartNotification {

    private BorderPane root;

    public SmartNotification() {
        createUI();
    }

    public BorderPane getView() {
        return root;
    }

    private void createUI() {

        root = new BorderPane();
        root.setStyle("-fx-background-color: #F5F7FB;");

        // =========================================================
        // HEADER
        // =========================================================

        HBox header = new HBox();
        header.setPadding(new Insets(20, 30, 20, 30));
        header.setAlignment(Pos.CENTER_LEFT);
        header.setSpacing(15);
        header.setStyle("-fx-background-color: white;");

        Label title = new Label("🔔 Smart Notifications");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        title.setTextFill(Color.web("#222222"));

        Label subtitle = new Label(
                "Stay updated and never miss an opportunity to donate"
        );
        subtitle.setFont(Font.font("Arial", 14));
        subtitle.setTextFill(Color.web("#777777"));

        VBox titleBox = new VBox(5, title, subtitle);

        Region headerSpacer = new Region();
        HBox.setHgrow(headerSpacer, Priority.ALWAYS);

        Button settingsBtn = new Button("⚙ Settings");
        settingsBtn.setStyle(
                "-fx-background-color: #F1F3F5;" +
                "-fx-text-fill: #333333;" +
                "-fx-font-size: 14px;" +
                "-fx-padding: 10 18;" +
                "-fx-background-radius: 10;"
        );

        header.getChildren().addAll(
                titleBox,
                headerSpacer,
                settingsBtn
        );

        root.setTop(header);

        // =========================================================
        // NOTIFICATION LIST
        // =========================================================

        VBox notificationContainer = new VBox(15);
        notificationContainer.setPadding(new Insets(25, 30, 30, 30));

        // Page heading
        Label heading = new Label("Your Smart Alerts");
        heading.setFont(Font.font("Arial", FontWeight.BOLD, 22));

        Label info = new Label(
                "Important notifications are automatically prioritized for you."
        );
        info.setTextFill(Color.web("#777777"));

        VBox headingBox = new VBox(5, heading, info);

        // =========================================================
        // URGENT NOTIFICATION
        // =========================================================

        VBox urgentCard = createNotificationCard(
                "🚨",
                "URGENT DONATION",
                "Food is urgently required near your location.",
                "50 food packets required • 2.5 km away",
                "#FFF0F0",
                "#D93025",
                "HELP NOW"
        );

        // =========================================================
        // FOOD EXPIRY
        // =========================================================

        VBox expiryCard = createNotificationCard(
                "🍱",
                "FOOD FRESHNESS ALERT",
                "Your donated food may expire soon.",
                "Your cooked food has approximately 2 hours remaining.",
                "#FFF8E7",
                "#E09B00",
                "DONATE NOW"
        );

        // =========================================================
        // SCHEDULED DONATION
        // =========================================================

        VBox scheduleCard = createNotificationCard(
                "⏰",
                "SCHEDULED DONATION",
                "It's your weekly donation time.",
                "Every Saturday • 10:00 AM",
                "#EEF5FF",
                "#2672EC",
                "DONATE"
        );

        // =========================================================
        // SMART SUGGESTION
        // =========================================================

        VBox smartCard = createNotificationCard(
                "🤖",
                "SMART SUGGESTION",
                "You usually donate food on weekends.",
                "Would you like to schedule your next donation?",
                "#F2EEFF",
                "#7048E8",
                "SCHEDULE"
        );

        // =========================================================
        // NGO UPDATE
        // =========================================================

        VBox acceptedCard = createNotificationCard(
                "✅",
                "DONATION ACCEPTED",
                "Helping Hands NGO accepted your donation.",
                "15 food packets • Pickup today at 6:30 PM",
                "#EAF8EF",
                "#2E9D50",
                "VIEW DETAILS"
        );

        // =========================================================
        // PICKUP REMINDER
        // =========================================================

        VBox pickupCard = createNotificationCard(
                "🚚",
                "PICKUP REMINDER",
                "Your donation pickup is approaching.",
                "Pickup scheduled today • 6:30 PM",
                "#EEF8F8",
                "#008B8B",
                "TRACK"
        );

        notificationContainer.getChildren().addAll(
                headingBox,
                urgentCard,
                expiryCard,
                scheduleCard,
                smartCard,
                acceptedCard,
                pickupCard
        );

        // ScrollPane
        ScrollPane scrollPane = new ScrollPane(notificationContainer);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle(
                "-fx-background-color: transparent;" +
                "-fx-border-color: transparent;"
        );

        root.setCenter(scrollPane);
    }

    // =============================================================
    // CREATE NOTIFICATION CARD
    // =============================================================

    private VBox createNotificationCard(
            String icon,
            String category,
            String message,
            String details,
            String backgroundColor,
            String accentColor,
            String buttonText
    ) {

        HBox card = new HBox(15);
        card.setPadding(new Insets(18));
        card.setAlignment(Pos.CENTER_LEFT);

        card.setStyle(
                "-fx-background-color: " + backgroundColor + ";" +
                "-fx-background-radius: 15;" +
                "-fx-border-radius: 15;" +
                "-fx-border-color: " + accentColor + ";" +
                "-fx-border-width: 0 0 0 5;"
        );

        // Icon
        Label iconLabel = new Label(icon);
        iconLabel.setFont(Font.font(27));

        StackPane iconBox = new StackPane(iconLabel);
        iconBox.setMinSize(55, 55);
        iconBox.setMaxSize(55, 55);
        iconBox.setStyle(
                "-fx-background-color: white;" +
                "-fx-background-radius: 15;"
        );

        // Text
        Label categoryLabel = new Label(category);
        categoryLabel.setFont(Font.font("Arial", FontWeight.BOLD, 12));
        categoryLabel.setTextFill(Color.web(accentColor));

        Label messageLabel = new Label(message);
        messageLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        messageLabel.setTextFill(Color.web("#222222"));

        Label detailsLabel = new Label(details);
        detailsLabel.setFont(Font.font("Arial", 13));
        detailsLabel.setTextFill(Color.web("#666666"));

        VBox textBox = new VBox(
                5,
                categoryLabel,
                messageLabel,
                detailsLabel
        );

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        // Action Button
        Button actionButton = new Button(buttonText);

        actionButton.setStyle(
                "-fx-background-color: " + accentColor + ";" +
                "-fx-text-fill: white;" +
                "-fx-font-weight: bold;" +
                "-fx-font-size: 12px;" +
                "-fx-padding: 10 16;" +
                "-fx-background-radius: 10;" +
                "-fx-cursor: hand;"
        );

        actionButton.setOnAction(e -> handleNotificationAction(buttonText));

        card.getChildren().addAll(
                iconBox,
                textBox,
                spacer,
                actionButton
        );

        VBox wrapper = new VBox(card);
        wrapper.setMaxWidth(Double.MAX_VALUE);

        return wrapper;
    }

    // =============================================================
    // BUTTON ACTIONS
    // =============================================================

    private void handleNotificationAction(String action) {

        switch (action) {

            case "HELP NOW":
                showMessage(
                        "Urgent Donation",
                        "Opening urgent donation requests..."
                );
                break;

            case "DONATE NOW":
                showMessage(
                        "Food Donation",
                        "Opening food donation page..."
                );
                break;

            case "DONATE":
                showMessage(
                        "Donation",
                        "Opening donation page..."
                );
                break;

            case "SCHEDULE":
                showMessage(
                        "Schedule Donation",
                        "Opening donation scheduler..."
                );
                break;

            case "VIEW DETAILS":
                showMessage(
                        "Donation Accepted",
                        "Showing donation and pickup details..."
                );
                break;

            case "TRACK":
                showMessage(
                        "Pickup Tracking",
                        "Opening pickup tracking..."
                );
                break;
        }
    }

    // =============================================================
    // MESSAGE
    // =============================================================

    private void showMessage(String title, String message) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();
    }
}