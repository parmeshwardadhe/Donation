package com.donation.view;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class DonorDashboard extends Application {

    private BorderPane root;

    @Override
    public void start(Stage primaryStage) {

        root = new BorderPane();

        root.setLeft(createSidebar());

        root.setCenter(createDashboard());

        Scene scene = new Scene(root, 1250, 750);

        primaryStage.setTitle("Shree - Donor Dashboard");

        primaryStage.setScene(scene);

        primaryStage.show();
    }


    // =========================================================
    // SIDEBAR
    // =========================================================

    private VBox createSidebar() {

        VBox sidebar = new VBox(8);

        sidebar.setPrefWidth(240);

        sidebar.setPadding(
                new Insets(20, 15, 20, 15)
        );

        sidebar.setStyle(
                "-fx-background-color: linear-gradient(to bottom, #17143B, #24205A);"
        );


       // =====================================================
// श्री LOGO
// =====================================================

Label logo = new Label("श्री");

logo.setTextFill(
        Color.web("#FFD76A")
);

logo.setFont(
        Font.font(
                "Arial",
                FontWeight.EXTRA_BOLD,
                32
        )
);


// =====================================================
// TAGLINE
// =====================================================

Label tagline = new Label(
        "Food & Cloth Donation"
);

tagline.setTextFill(
        Color.web("#B9B6D8")
);

tagline.setFont(
        Font.font(
                "Arial",
                12
        )
);


// =====================================================
// GANESH MURTI
// =====================================================

Image ganeshImage = new Image(
        getClass()
                .getResourceAsStream( "/assets/images/Ganesh.png")
);

ImageView ganeshView =
        new ImageView(ganeshImage);

ganeshView.setFitWidth(100);

ganeshView.setFitHeight(100);

ganeshView.setPreserveRatio(true);


// =====================================================
// LOGO BOX
// =====================================================

VBox logoBox = new VBox(
        5,
        logo,
        tagline,
        ganeshView
);

logoBox.setAlignment(
        Pos.CENTER
);

logoBox.setPadding(
        new Insets(5, 0, 15, 0)
);

        // =====================================================
        // PROFILE CARD
        // =====================================================

        HBox userCard = new HBox(10);

        userCard.setAlignment(
                Pos.CENTER_LEFT
        );

        userCard.setPadding(
                new Insets(12)
        );

        userCard.setStyle(
                "-fx-background-color: #302A6B;" +
                "-fx-background-radius: 14;"
        );


        Label userIcon =
                new Label("👤");

        userIcon.setFont(
                Font.font(25)
        );


        Label userName =
                new Label(
                        "Foodies Restaurant"
                );

        userName.setTextFill(
                Color.WHITE
        );

        userName.setFont(
                Font.font(
                        "Arial",
                        FontWeight.BOLD,
                        13
                )
        );


        Label userRole =
                new Label("Donor");

        userRole.setTextFill(
                Color.web("#B9B6D8")
        );

        userRole.setFont(
                Font.font(11)
        );


        VBox userInfo =
                new VBox(
                        2,
                        userName,
                        userRole
                );


        userCard.getChildren().addAll(
                userIcon,
                userInfo
        );


        // =====================================================
        // MAIN MENU
        // =====================================================

        Label menuTitle =
                new Label("MAIN MENU");

        menuTitle.setTextFill(
                Color.web("#8884B5")
        );

        menuTitle.setFont(
                Font.font(
                        "Arial",
                        FontWeight.BOLD,
                        10
                )
        );

        menuTitle.setPadding(
                new Insets(15, 10, 5, 10)
        );


        // =====================================================
        // MENU BUTTONS
        // =====================================================

        Button dashboardBtn =
                createMenuButton("⌂", "Dashboard");

        Button nearbyBtn =
                createMenuButton("📍", "Nearby NGO");

        Button rankingBtn =
                createMenuButton("🏆", "Ranking");

        Button historyBtn =
                createMenuButton("📋", "Donation History");

        Button postsBtn =
        createMenuButton("📱", "Posts");

        Button notificationBtn =
                createMenuButton(
                        "🔔",
                        "Smart Notifications"
                );

        Button profileBtn =
                createMenuButton("👤", "Profile");

        Button settingsBtn =
                createMenuButton("⚙", "Settings");


        // =====================================================
        // BUTTON ACTIONS
        // =====================================================

        dashboardBtn.setOnAction(e -> {

            root.setCenter(
                    createDashboard()
            );

        });


       nearbyBtn.setOnAction(e -> {

    System.out.println("NEARBY NGO BUTTON CLICKED");

    NearbyNGO nearbyNGO =
            new NearbyNGO();

    root.setCenter(
            nearbyNGO.getView()
    );

});


        rankingBtn.setOnAction(e -> {

            root.setCenter(
                    createSimplePage(
                            "Donor Ranking",
                            "See top donors and your contribution ranking."
                    )
            );

        });


        historyBtn.setOnAction(e -> {

            root.setCenter(
                    createSimplePage(
                            "Donation History",
                            "View all your previous food and cloth donations."
                    )
            );

        });

        postsBtn.setOnAction(e -> {

    PostDonar postsPage =
            new PostDonar();

    root.setCenter(
            postsPage.getView()
    );

});


      notificationBtn.setOnAction(e -> {

    SmartNotification smartNotification =
            new SmartNotification();

    root.setCenter(smartNotification.getView());
});


        profileBtn.setOnAction(e -> {
                ProfilePage profilePage = new ProfilePage();
        root.setCenter(profilePage.getView());
});

        settingsBtn.setOnAction(e -> {

            root.setCenter(
                    createSimplePage(
                            "Settings",
                            "Manage your application settings."
                    )
            );

        });


        // =====================================================
        // SPACE
        // =====================================================

        Region space =
                new Region();

        VBox.setVgrow(
                space,
                Priority.ALWAYS
        );


        // =====================================================
        // IMPACT CARD
        // =====================================================

        VBox impactCard =
                new VBox(5);

        impactCard.setPadding(
                new Insets(15)
        );

        impactCard.setStyle(
                "-fx-background-color: #302A6B;" +
                "-fx-background-radius: 15;"
        );


        Label impactTitle =
                new Label(
                        "💚 Your Impact"
                );

        impactTitle.setTextFill(
                Color.WHITE
        );

        impactTitle.setFont(
                Font.font(
                        "Arial",
                        FontWeight.BOLD,
                        14
                )
        );


        Label impactText =
                new Label(
                        "Every donation creates\n"
                        + "hope for someone."
                );

        impactText.setTextFill(
                Color.web("#D5D2F2")
        );

        impactText.setFont(
                Font.font(11)
        );


        impactCard.getChildren().addAll(
                impactTitle,
                impactText
        );


        // =====================================================
        // LOGOUT
        // =====================================================

        Button logoutBtn =
                createMenuButton(
                        "↪",
                        "Logout"
                );


        logoutBtn.setOnAction(e -> {

            System.out.println(
                    "Logout clicked"
            );

        });


        // =====================================================
        // ADD SIDEBAR COMPONENTS
        // =====================================================

        sidebar.getChildren().addAll(

                logoBox,

                userCard,

                menuTitle,

                dashboardBtn,
                nearbyBtn,
                rankingBtn,
                historyBtn,
                 postsBtn,
                notificationBtn,
                profileBtn,
                settingsBtn,

                space,

                impactCard,

                logoutBtn
        );


        return sidebar;
    }


    // =========================================================
    // MENU BUTTON
    // =========================================================

    private Button createMenuButton(
            String icon,
            String text) {

        Button button =
                new Button();


        HBox content =
                new HBox(13);


        content.setAlignment(
                Pos.CENTER_LEFT
        );


        Label iconLabel =
                new Label(icon);

        iconLabel.setFont(
                Font.font(18)
        );


        Label textLabel =
                new Label(text);

        textLabel.setTextFill(
                Color.WHITE
        );

        textLabel.setFont(
                Font.font(
                        "Arial",
                        FontWeight.BOLD,
                        13
                )
        );


        content.getChildren().addAll(
                iconLabel,
                textLabel
        );


        button.setGraphic(
                content
        );


        button.setPrefWidth(
                210
        );

        button.setPrefHeight(
                45
        );


        button.setAlignment(
                Pos.CENTER_LEFT
        );


        button.setStyle(
                "-fx-background-color: transparent;" +
                "-fx-background-radius: 10;" +
                "-fx-cursor: hand;"
        );


        button.setOnMouseEntered(e -> {

            button.setStyle(
                    "-fx-background-color: #393475;" +
                    "-fx-background-radius: 10;" +
                    "-fx-cursor: hand;"
            );

        });


        button.setOnMouseExited(e -> {

            button.setStyle(
                    "-fx-background-color: transparent;" +
                    "-fx-background-radius: 10;" +
                    "-fx-cursor: hand;"
            );

        });


        return button;
    }


    // =========================================================
    // DASHBOARD
    // =========================================================

    private VBox createDashboard() {

        VBox dashboard =
                new VBox(25);


        dashboard.setPadding(
                new Insets(40)
        );


        dashboard.setStyle(
                "-fx-background-color: #F6F7FB;"
        );


        // =====================================================
        // WELCOME
        // =====================================================

        HBox header =
                new HBox();


        header.setAlignment(
                Pos.CENTER_LEFT
        );


        VBox welcomeBox =
                new VBox(6);


        Label welcome =
                new Label(
                        "Welcome back 👋"
                );


        welcome.setFont(
                Font.font(
                        "Arial",
                        FontWeight.BOLD,
                        30
                )
        );


        welcome.setTextFill(
                Color.web("#17143B")
        );


        Label subtitle =
                new Label(
                        "Make a difference today with your donation."
                );


        subtitle.setTextFill(
                Color.web("#777777")
        );


        subtitle.setFont(
                Font.font(14)
        );


        welcomeBox.getChildren().addAll(
                welcome,
                subtitle
        );


        Region headerSpace =
                new Region();


        HBox.setHgrow(
                headerSpace,
                Priority.ALWAYS
        );


        Button notification =
                new Button("🔔");


        notification.setPrefSize(
                50,
                50
        );


        notification.setStyle(
                "-fx-background-color: white;" +
                "-fx-background-radius: 12;" +
                "-fx-border-color: #E5E7EB;" +
                "-fx-border-radius: 12;" +
                "-fx-cursor: hand;"
        );


        header.getChildren().addAll(
                welcomeBox,
                headerSpace,
                notification
        );


        // =====================================================
        // DONATION TITLE
        // =====================================================

        VBox chooseBox =
                new VBox(5);


        Label chooseTitle =
                new Label(
                        "What would you like to donate?"
                );


        chooseTitle.setFont(
                Font.font(
                        "Arial",
                        FontWeight.BOLD,
                        21
                )
        );


        chooseTitle.setTextFill(
                Color.web("#222222")
        );


        Label chooseSubtitle =
                new Label(
                        "Choose one option to start your donation."
                );


        chooseSubtitle.setTextFill(
                Color.web("#888888")
        );


        chooseBox.getChildren().addAll(
                chooseTitle,
                chooseSubtitle
        );


        // =====================================================
        // DONATION CARDS
        // =====================================================

        HBox donationCards =
                new HBox(25);


        VBox foodCard =
                createDonationCard(
                        "🍱",
                        "Food Donation",
                        "Donate fresh and surplus food to people who need it. "
                        + "Share meals, reduce food waste and make a meaningful "
                        + "difference in your community.",
                        "#FFF4E6"
                );


        VBox clothCard =
                createDonationCard(
                        "👕",
                        "Cloth Donation",
                        "Donate clean and useful clothes to people in need. "
                        + "Your unused clothes can bring comfort and dignity "
                        + "to someone.",
                        "#EEF2FF"
                );


        HBox.setHgrow(
                foodCard,
                Priority.ALWAYS
        );


        HBox.setHgrow(
                clothCard,
                Priority.ALWAYS
        );


        donationCards.getChildren().addAll(
                foodCard,
                clothCard
        );


        // =====================================================
        // IMPACT
        // =====================================================

        HBox impact =
                createImpactSection();


        dashboard.getChildren().addAll(

                header,

                chooseBox,

                donationCards,

                impact
        );


        return dashboard;
    }


    // =========================================================
    // DONATION CARD
    // =========================================================

    private VBox createDonationCard(
            String icon,
            String title,
            String description,
            String iconBackground) {


        VBox card =
                new VBox(15);


        card.setPadding(
                new Insets(30)
        );


        card.setPrefHeight(
                300
        );


        card.setMinHeight(
                300
        );


        card.setMaxWidth(
                Double.MAX_VALUE
        );


        card.setStyle(
                "-fx-background-color: white;" +
                "-fx-background-radius: 20;" +
                "-fx-border-color: #E6E7EE;" +
                "-fx-border-radius: 20;"
        );


        // =====================================================
        // ICON
        // =====================================================

        StackPane iconBox =
                new StackPane();


        iconBox.setPrefSize(
                70,
                70
        );


        iconBox.setMaxSize(
                70,
                70
        );


        iconBox.setStyle(
                "-fx-background-color: "
                + iconBackground + ";" +
                "-fx-background-radius: 18;"
        );


        Label iconLabel =
                new Label(icon);


        iconLabel.setFont(
                Font.font(35)
        );


        iconBox.getChildren().add(
                iconLabel
        );


        // =====================================================
        // TITLE
        // =====================================================

        Label titleLabel =
                new Label(title);


        titleLabel.setFont(
                Font.font(
                        "Arial",
                        FontWeight.BOLD,
                        24
                )
        );


        titleLabel.setTextFill(
                Color.web("#17143B")
        );


        // =====================================================
        // DESCRIPTION
        // =====================================================

        Label descriptionLabel =
                new Label(description);


        descriptionLabel.setTextFill(
                Color.web("#777777")
        );


        descriptionLabel.setFont(
                Font.font(
                        "Arial",
                        14
                )
        );


        // VERY IMPORTANT
        // Full description will be visible

        descriptionLabel.setWrapText(
                true
        );


        descriptionLabel.setMaxWidth(
                Double.MAX_VALUE
        );


        // =====================================================
        // DONATE BUTTON
        // =====================================================

        Button donateButton =
                new Button(
                        "Donate Now  →"
                );


        donateButton.setPrefWidth(
                165
        );


        donateButton.setPrefHeight(
                42
        );


        donateButton.setTextFill(
                Color.WHITE
        );


        donateButton.setFont(
                Font.font(
                        "Arial",
                        FontWeight.BOLD,
                        13
                )
        );


        donateButton.setStyle(
                "-fx-background-color: #17143B;" +
                "-fx-background-radius: 10;" +
                "-fx-cursor: hand;"
        );


        // =====================================================
        // FOOD DONATION
        // =====================================================

        if (title.equals("Food Donation")) {

            donateButton.setOnAction(e -> {

                DonateFood donateFood =
                        new DonateFood();

                root.setCenter(
                        donateFood.getView()
                );

            });

        }


        // =====================================================
        // CLOTH DONATION
        // =====================================================

        if (title.equals("Cloth Donation")) {

            donateButton.setOnAction(e -> {

                DonateClothes donateClothes =
                        new DonateClothes();

                root.setCenter(
                        donateClothes.getView()
                );

            });

        }


        // =====================================================
        // BUTTON HOVER
        // =====================================================

        donateButton.setOnMouseEntered(e -> {

            donateButton.setStyle(
                    "-fx-background-color: #302A6B;" +
                    "-fx-background-radius: 10;" +
                    "-fx-cursor: hand;"
            );

        });


        donateButton.setOnMouseExited(e -> {

            donateButton.setStyle(
                    "-fx-background-color: #17143B;" +
                    "-fx-background-radius: 10;" +
                    "-fx-cursor: hand;"
            );

        });


        card.getChildren().addAll(

                iconBox,

                titleLabel,

                descriptionLabel,

                donateButton
        );


        return card;
    }


    // =========================================================
    // IMPACT SECTION
    // =========================================================

    private HBox createImpactSection() {

        HBox box =
                new HBox();


        box.setPadding(
                new Insets(22)
        );


        box.setAlignment(
                Pos.CENTER_LEFT
        );


        box.setSpacing(
                20
        );


        box.setStyle(
                "-fx-background-color: #17143B;" +
                "-fx-background-radius: 18;"
        );


        Label icon =
                new Label("💚");


        icon.setFont(
                Font.font(30)
        );


        VBox text =
                new VBox(4);


        Label title =
                new Label(
                        "Small donations. Big impact."
                );


        title.setTextFill(
                Color.WHITE
        );


        title.setFont(
                Font.font(
                        "Arial",
                        FontWeight.BOLD,
                        17
                )
        );


        Label subtitle =
                new Label(
                        "Your contribution can bring food, clothing and hope to someone."
                );


        subtitle.setTextFill(
                Color.web("#C9C6E8")
        );


        subtitle.setFont(
                Font.font(12)
        );


        text.getChildren().addAll(
                title,
                subtitle
        );


        Region space =
                new Region();


        HBox.setHgrow(
                space,
                Priority.ALWAYS
        );


        Label shree =
                new Label(
                        "SHREE"
                );


        shree.setTextFill(
                Color.web("#FFD76A")
        );


        shree.setFont(
                Font.font(
                        "Arial",
                        FontWeight.EXTRA_BOLD,
                        16
                )
        );


        box.getChildren().addAll(
                icon,
                text,
                space,
                shree
        );


        return box;
    }


    // =========================================================
    // SIMPLE PAGE
    // =========================================================

    private VBox createSimplePage(
            String title,
            String description) {


        VBox page =
                new VBox(15);


        page.setPadding(
                new Insets(40)
        );


        page.setStyle(
                "-fx-background-color: #F6F7FB;"
        );


        Label titleLabel =
                new Label(title);


        titleLabel.setFont(
                Font.font(
                        "Arial",
                        FontWeight.BOLD,
                        30
                )
        );


        titleLabel.setTextFill(
                Color.web("#17143B")
        );


        Label descriptionLabel =
                new Label(description);


        descriptionLabel.setFont(
                Font.font(15)
        );


        descriptionLabel.setTextFill(
                Color.web("#777777")
        );


        page.getChildren().addAll(
                titleLabel,
                descriptionLabel
        );


        return page;
    }
}


    // =========================================================
    // MAIN
    // =========================================================
