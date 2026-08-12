package com.donation.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class ProfilePage {

    private BorderPane root;

    public ProfilePage() {
        createUI();
    }

    public BorderPane getView() {
        return root;
    }

    private void createUI() {

        root = new BorderPane();
        root.setStyle("-fx-background-color: #F5F7FA;");

        // ==============================
        // TOP HEADER
        // ==============================

        HBox header = new HBox();
        header.setAlignment(Pos.CENTER_LEFT);
        header.setPadding(new Insets(18, 30, 18, 30));
        header.setSpacing(20);

        Text pageTitle = new Text("My Profile");
        pageTitle.setFont(Font.font("Arial", FontWeight.BOLD, 25));
        pageTitle.setFill(Color.web("#17202A"));

        Region headerSpacer = new Region();
        HBox.setHgrow(headerSpacer, Priority.ALWAYS);

        Button notificationBtn = new Button("🔔");
        notificationBtn.setStyle(
                "-fx-background-color: white;" +
                "-fx-background-radius: 12;" +
                "-fx-font-size: 18;" +
                "-fx-cursor: hand;"
        );

        Button settingsBtn = new Button("⚙");
        settingsBtn.setStyle(
                "-fx-background-color: white;" +
                "-fx-background-radius: 12;" +
                "-fx-font-size: 18;" +
                "-fx-cursor: hand;"
        );

        header.getChildren().addAll(
                pageTitle,
                headerSpacer,
                notificationBtn,
                settingsBtn
        );

        root.setTop(header);

        // ==============================
        // MAIN CONTENT
        // ==============================

        VBox mainContent = new VBox(25);
        mainContent.setPadding(new Insets(10, 35, 40, 35));

        // ==============================
        // PROFILE HERO
        // ==============================

        HBox profileHero = new HBox(25);
        profileHero.setAlignment(Pos.CENTER_LEFT);
        profileHero.setPadding(new Insets(28));

        profileHero.setStyle(
                "-fx-background-color: linear-gradient(to right, #0F9D58, #34C759);" +
                "-fx-background-radius: 22;"
        );

        // Avatar
        StackPane avatarContainer = new StackPane();
        avatarContainer.setPrefSize(115, 115);
        avatarContainer.setMinSize(115, 115);
        avatarContainer.setMaxSize(115, 115);

        avatarContainer.setStyle(
                "-fx-background-color: white;" +
                "-fx-background-radius: 60;" +
                "-fx-border-color: white;" +
                "-fx-border-width: 5;" +
                "-fx-border-radius: 60;"
        );

        Text avatar = new Text("PD");
        avatar.setFont(Font.font("Arial", FontWeight.BOLD, 38));
        avatar.setFill(Color.web("#0F9D58"));

        avatarContainer.getChildren().add(avatar);

        // Profile information
        VBox profileInfo = new VBox(7);

        HBox nameRow = new HBox(8);
        nameRow.setAlignment(Pos.CENTER_LEFT);

        Text name = new Text("Parmeshwar Dadhe");
        name.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        name.setFill(Color.WHITE);

        Label verified = new Label("✓ Verified");
        verified.setStyle(
                "-fx-background-color: rgba(255,255,255,0.2);" +
                "-fx-text-fill: white;" +
                "-fx-padding: 5 10;" +
                "-fx-background-radius: 15;" +
                "-fx-font-weight: bold;"
        );

        nameRow.getChildren().addAll(name, verified);

        Text role = new Text("Food Donor • Community Volunteer");
        role.setFont(Font.font("Arial", FontWeight.NORMAL, 15));
        role.setFill(Color.WHITE);

        Text location = new Text("📍 Pune, Maharashtra");
        location.setFont(Font.font("Arial", FontWeight.NORMAL, 14));
        location.setFill(Color.web("#E8FFF0"));

        Text joined = new Text("🌱 Member since 2026");
        joined.setFont(Font.font("Arial", FontWeight.NORMAL, 14));
        joined.setFill(Color.web("#E8FFF0"));

        profileInfo.getChildren().addAll(
                nameRow,
                role,
                location,
                joined
        );

        Region heroSpacer = new Region();
        HBox.setHgrow(heroSpacer, Priority.ALWAYS);

        Button editProfile = new Button("✎  Edit Profile");

        editProfile.setStyle(
                "-fx-background-color: white;" +
                "-fx-text-fill: #0F9D58;" +
                "-fx-font-weight: bold;" +
                "-fx-font-size: 14;" +
                "-fx-padding: 11 18;" +
                "-fx-background-radius: 12;" +
                "-fx-cursor: hand;"
        );

        editProfile.setOnAction(e -> showEditProfile());

        profileHero.getChildren().addAll(
                avatarContainer,
                profileInfo,
                heroSpacer,
                editProfile
        );

        // ==============================
        // STATISTICS
        // ==============================

        HBox statistics = new HBox(18);

        statistics.getChildren().addAll(
                createStatCard("🍱", "48", "Food Donations"),
                createStatCard("❤️", "1,240", "People Helped"),
                createStatCard("📸", "26", "Posts"),
                createStatCard("🏆", "8", "Achievements")
        );

        // ==============================
        // TWO COLUMN AREA
        // ==============================

        HBox contentArea = new HBox(22);

        VBox leftColumn = new VBox(22);
        VBox rightColumn = new VBox(22);

        // ==============================
        // ABOUT CARD
        // ==============================

        VBox aboutCard = createCard();

        Text aboutTitle = createTitle("About Me");

        Text aboutText = new Text(
                "I believe that no good food should go to waste. " +
                "I regularly donate surplus food and support NGOs " +
                "working towards a hunger-free community."
        );

        aboutText.setWrappingWidth(500);
        aboutText.setFont(Font.font("Arial", 14));
        aboutText.setFill(Color.web("#667085"));

        aboutCard.getChildren().addAll(
                aboutTitle,
                aboutText
        );

        // ==============================
        // PERSONAL INFORMATION
        // ==============================

        VBox personalCard = createCard();

        Text personalTitle = createTitle("Personal Information");

        personalCard.getChildren().addAll(
                personalTitle,
                createInfoRow("👤", "Full Name", "Parmeshwar Dadhe"),
                createInfoRow("✉", "Email", "parmeshwar@example.com"),
                createInfoRow("📱", "Phone", "+91 XXXXX XXXXX"),
                createInfoRow("📍", "Location", "Pune, Maharashtra")
        );

        // ==============================
        // ACHIEVEMENTS
        // ==============================

        VBox achievementCard = createCard();

        Text achievementTitle = createTitle("Achievements");

        HBox achievements = new HBox(12);

        achievements.getChildren().addAll(
                createAchievement("🥇", "Top Donor", "50+ Donations"),
                createAchievement("❤️", "Helper", "1000+ People"),
                createAchievement("🌱", "Eco Hero", "Food Saver")
        );

        achievementCard.getChildren().addAll(
                achievementTitle,
                achievements
        );

        // ==============================
        // IMPACT CARD
        // ==============================

        VBox impactCard = createCard();

        Text impactTitle = createTitle("Your Impact");

        Text impactNumber = new Text("1,240");
        impactNumber.setFont(Font.font("Arial", FontWeight.BOLD, 36));
        impactNumber.setFill(Color.web("#0F9D58"));

        Text impactText = new Text(
                "people have benefited from your donations"
        );

        impactText.setFont(Font.font("Arial", 14));
        impactText.setFill(Color.web("#667085"));

        ProgressBar progress = new ProgressBar(0.78);
        progress.setPrefWidth(400);
        progress.setStyle(
                "-fx-accent: #0F9D58;"
        );

        Text goal = new Text("78% of your yearly impact goal");
        goal.setFont(Font.font("Arial", 12));
        goal.setFill(Color.web("#98A2B3"));

        impactCard.getChildren().addAll(
                impactTitle,
                impactNumber,
                impactText,
                progress,
                goal
        );

        // ==============================
        // RECENT ACTIVITY
        // ==============================

        VBox activityCard = createCard();

        Text activityTitle = createTitle("Recent Activity");

        activityCard.getChildren().addAll(
                activityTitle,
                createActivity(
                        "🍱",
                        "Food Donation",
                        "Donated 25 meal boxes",
                        "2 hours ago"
                ),
                createActivity(
                        "❤️",
                        "Post Liked",
                        "Someone liked your donation post",
                        "Yesterday"
                ),
                createActivity(
                        "🏆",
                        "Achievement Unlocked",
                        "You earned Top Donor badge",
                        "3 days ago"
                )
        );

        leftColumn.getChildren().addAll(
                aboutCard,
                personalCard
        );

        rightColumn.getChildren().addAll(
                achievementCard,
                impactCard,
                activityCard
        );

        contentArea.getChildren().addAll(
                leftColumn,
                rightColumn
        );

        HBox.setHgrow(leftColumn, Priority.ALWAYS);
        HBox.setHgrow(rightColumn, Priority.ALWAYS);

        mainContent.getChildren().addAll(
                profileHero,
                statistics,
                contentArea
        );

        ScrollPane scrollPane = new ScrollPane(mainContent);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle(
                "-fx-background-color: transparent;" +
                "-fx-background: transparent;"
        );

        root.setCenter(scrollPane);
    }

    // =========================================================
    // STAT CARD
    // =========================================================

    private VBox createStatCard(
            String icon,
            String number,
            String label
    ) {

        VBox card = new VBox(8);

        card.setAlignment(Pos.CENTER_LEFT);
        card.setPadding(new Insets(20));
        card.setPrefWidth(220);

        card.setStyle(
                "-fx-background-color: white;" +
                "-fx-background-radius: 18;"
        );

        DropShadow shadow = new DropShadow();
        shadow.setRadius(12);
        shadow.setOffsetY(4);
        shadow.setColor(Color.rgb(0, 0, 0, 0.08));

        card.setEffect(shadow);

        Text iconText = new Text(icon);
        iconText.setFont(Font.font(24));

        Text numberText = new Text(number);
        numberText.setFont(Font.font("Arial", FontWeight.BOLD, 27));
        numberText.setFill(Color.web("#17202A"));

        Text labelText = new Text(label);
        labelText.setFont(Font.font("Arial", 13));
        labelText.setFill(Color.web("#667085"));

        card.getChildren().addAll(
                iconText,
                numberText,
                labelText
        );

        return card;
    }

    // =========================================================
    // CARD
    // =========================================================

    private VBox createCard() {

        VBox card = new VBox(18);

        card.setPadding(new Insets(23));

        card.setStyle(
                "-fx-background-color: white;" +
                "-fx-background-radius: 18;"
        );

        DropShadow shadow = new DropShadow();
        shadow.setRadius(10);
        shadow.setOffsetY(3);
        shadow.setColor(Color.rgb(0, 0, 0, 0.06));

        card.setEffect(shadow);

        HBox.setHgrow(card, Priority.ALWAYS);

        return card;
    }

    // =========================================================
    // TITLE
    // =========================================================

    private Text createTitle(String title) {

        Text text = new Text(title);

        text.setFont(
                Font.font(
                        "Arial",
                        FontWeight.BOLD,
                        19
                )
        );

        text.setFill(Color.web("#17202A"));

        return text;
    }

    // =========================================================
    // INFORMATION ROW
    // =========================================================

    private HBox createInfoRow(
            String icon,
            String title,
            String value
    ) {

        HBox row = new HBox(15);

        row.setAlignment(Pos.CENTER_LEFT);

        Text iconText = new Text(icon);
        iconText.setFont(Font.font(20));

        VBox details = new VBox(3);

        Text titleText = new Text(title);
        titleText.setFont(
                Font.font(
                        "Arial",
                        FontWeight.BOLD,
                        12
                )
        );

        titleText.setFill(Color.web("#98A2B3"));

        Text valueText = new Text(value);
        valueText.setFont(Font.font("Arial", 14));
        valueText.setFill(Color.web("#344054"));

        details.getChildren().addAll(
                titleText,
                valueText
        );

        row.getChildren().addAll(
                iconText,
                details
        );

        return row;
    }

    // =========================================================
    // ACHIEVEMENT
    // =========================================================

    private VBox createAchievement(
            String icon,
            String title,
            String subtitle
    ) {

        VBox box = new VBox(7);

        box.setAlignment(Pos.CENTER);
        box.setPadding(new Insets(15));

        box.setPrefWidth(130);

        box.setStyle(
                "-fx-background-color: #F0FDF4;" +
                "-fx-background-radius: 14;"
        );

        Text iconText = new Text(icon);
        iconText.setFont(Font.font(27));

        Text titleText = new Text(title);
        titleText.setFont(
                Font.font(
                        "Arial",
                        FontWeight.BOLD,
                        13
                )
        );

        titleText.setFill(Color.web("#166534"));

        Text subtitleText = new Text(subtitle);
        subtitleText.setFont(Font.font("Arial", 11));
        subtitleText.setFill(Color.web("#667085"));

        box.getChildren().addAll(
                iconText,
                titleText,
                subtitleText
        );

        return box;
    }

    // =========================================================
    // ACTIVITY
    // =========================================================

    private HBox createActivity(
            String icon,
            String title,
            String description,
            String time
    ) {

        HBox row = new HBox(15);

        row.setAlignment(Pos.CENTER_LEFT);

        StackPane iconBox = new StackPane();

        iconBox.setPrefSize(42, 42);

        iconBox.setStyle(
                "-fx-background-color: #F0FDF4;" +
                "-fx-background-radius: 12;"
        );

        Text iconText = new Text(icon);
        iconText.setFont(Font.font(20));

        iconBox.getChildren().add(iconText);

        VBox details = new VBox(4);

        Text titleText = new Text(title);
        titleText.setFont(
                Font.font(
                        "Arial",
                        FontWeight.BOLD,
                        13
                )
        );

        Text descText = new Text(description);
        descText.setFont(Font.font("Arial", 12));
        descText.setFill(Color.web("#667085"));

        details.getChildren().addAll(
                titleText,
                descText
        );

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Text timeText = new Text(time);
        timeText.setFont(Font.font("Arial", 11));
        timeText.setFill(Color.web("#98A2B3"));

        row.getChildren().addAll(
                iconBox,
                details,
                spacer,
                timeText
        );

        return row;
    }

    // =========================================================
    // EDIT PROFILE WINDOW
    // =========================================================

    private void showEditProfile() {

        Stage stage = new Stage();

        stage.setTitle("Edit Profile");

        VBox box = new VBox(18);

        box.setPadding(new Insets(30));

        box.setPrefWidth(430);

        box.setStyle(
                "-fx-background-color: white;"
        );

        Text title = new Text("Edit Profile");

        title.setFont(
                Font.font(
                        "Arial",
                        FontWeight.BOLD,
                        25
                )
        );

        TextField name = new TextField("Parmeshwar Dadhe");
        name.setPromptText("Full Name");

        TextField email = new TextField("parmeshwar@example.com");
        email.setPromptText("Email");

        TextField phone = new TextField("+91 XXXXX XXXXX");
        phone.setPromptText("Phone");

        TextField location = new TextField("Pune, Maharashtra");
        location.setPromptText("Location");

        Button save = new Button("Save Changes");

        save.setMaxWidth(Double.MAX_VALUE);

        save.setStyle(
                "-fx-background-color: #0F9D58;" +
                "-fx-text-fill: white;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 12;" +
                "-fx-background-radius: 10;" +
                "-fx-cursor: hand;"
        );

        save.setOnAction(e -> stage.close());

        box.getChildren().addAll(
                title,
                name,
                email,
                phone,
                location,
                save
        );

        Scene scene = new Scene(box);

        stage.setScene(scene);

        stage.show();
    }
}
