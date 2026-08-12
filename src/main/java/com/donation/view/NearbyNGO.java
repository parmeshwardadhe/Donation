package com.donation.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

import javafx.scene.paint.Color;

import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.TextAlignment;


public class NearbyNGO{

    private VBox root;


    // =====================================================
    // CONSTRUCTOR
    // =====================================================

    public NearbyNGO() {

        root = createPage();

    }


    // =====================================================
    // GET VIEW
    // =====================================================

    public VBox getView() {

        return root;

    }


    // =====================================================
    // MAIN PAGE
    // =====================================================

    private VBox createPage() {

        VBox page = new VBox(20);

        page.setPadding(
                new Insets(35)
        );

        page.setStyle(
                "-fx-background-color: #F6F7FB;"
        );


        // =================================================
        // HEADER
        // =================================================

        HBox header = new HBox();

        header.setAlignment(
                Pos.CENTER_LEFT
        );


        VBox titleBox = new VBox(5);


        Label title = new Label(
                "Nearby NGOs"
        );

        title.setFont(
                Font.font(
                        "Arial",
                        FontWeight.BOLD,
                        30
                )
        );

        title.setTextFill(
                Color.web("#17143B")
        );


        Label subtitle = new Label(
                "Find trusted NGOs near your location."
        );

        subtitle.setFont(
                Font.font(14)
        );

        subtitle.setTextFill(
                Color.web("#777777")
        );


        titleBox.getChildren().addAll(
                title,
                subtitle
        );


        // =================================================
        // HEADER SPACE
        // =================================================

        Region headerSpace =
                new Region();

        HBox.setHgrow(
                headerSpace,
                Priority.ALWAYS
        );



        // SEARC

        TextField searchField =
                new TextField();

        searchField.setPromptText(
                "🔍  Search NGO..."
        );

        searchField.setPrefWidth(
                240
        );

        searchField.setPrefHeight(
                42
        );

        searchField.setStyle(
                "-fx-background-color: white;" +
                "-fx-background-radius: 10;" +
                "-fx-border-color: #E1E3EA;" +
                "-fx-border-radius: 10;" +
                "-fx-padding: 0 15 0 15;"
        );


        header.getChildren().addAll(
                titleBox,
                headerSpace,
                searchField
        );


        // =================================================
        // LOCATION CARD
        // =================================================

        HBox locationCard =
                createLocationCard();


        // =================================================
        // FILTERS
        // =================================================

        HBox filters =
                createFilters();


        // =================================================
        // SECTION HEADER
        // =================================================

        HBox sectionHeader =
                new HBox();

        sectionHeader.setAlignment(
                Pos.CENTER_LEFT
        );


        Label nearbyTitle =
                new Label(
                        "NGOs Near You"
                );

        nearbyTitle.setFont(
                Font.font(
                        "Arial",
                        FontWeight.BOLD,
                        20
                )
        );


        Region sectionSpace =
                new Region();

        HBox.setHgrow(
                sectionSpace,
                Priority.ALWAYS
        );


        Label count =
                new Label(
                        "6 NGOs found"
                );

        count.setTextFill(
                Color.web("#777777")
        );

        count.setFont(
                Font.font(13)
        );


        sectionHeader.getChildren().addAll(
                nearbyTitle,
                sectionSpace,
                count
        );


        // =================================================
        // NGO CARDS
        // =================================================

        HBox ngoCards =
                new HBox(18);


        VBox ngo1 =
                createNGOCard(
                        "Helping Hands NGO",
                        "1.2 km",
                        "4.8",
                        true,
                        true
                );


        VBox ngo2 =
                createNGOCard(
                        "Hope Foundation",
                        "2.4 km",
                        "4.7",
                        true,
                        false
                );


        VBox ngo3 =
                createNGOCard(
                        "Care & Share NGO",
                        "3.1 km",
                        "4.6",
                        false,
                        true
                );


        HBox.setHgrow(
                ngo1,
                Priority.ALWAYS
        );

        HBox.setHgrow(
                ngo2,
                Priority.ALWAYS
        );

        HBox.setHgrow(
                ngo3,
                Priority.ALWAYS
        );


        ngoCards.getChildren().addAll(
                ngo1,
                ngo2,
                ngo3
        );


        // =================================================
        // MAP
        // =================================================

        VBox map =
                createMapSection();


        // =================================================
        // ADD EVERYTHING
        // =================================================

        page.getChildren().addAll(

                header,

                locationCard,

                filters,

                sectionHeader,

                ngoCards,

                map
        );


        return page;
    }


    // =====================================================
    // LOCATION CARD
    // =====================================================

    private HBox createLocationCard() {

        HBox card =
                new HBox(15);

        card.setAlignment(
                Pos.CENTER_LEFT
        );

        card.setPadding(
                new Insets(15, 20, 15, 20)
        );

        card.setStyle(
                "-fx-background-color: #EDEBFF;" +
                "-fx-background-radius: 14;"
        );


        Label icon =
                new Label("📍");

        icon.setFont(
                Font.font(25)
        );


        VBox text =
                new VBox(3);


        Label title =
                new Label(
                        "Your Location"
                );

        title.setFont(
                Font.font(
                        "Arial",
                        FontWeight.BOLD,
                        13
                )
        );


        Label location =
                new Label(
                        "Pune, Maharashtra"
                );

        location.setTextFill(
                Color.web("#666666")
        );


        text.getChildren().addAll(
                title,
                location
        );


        Region space =
                new Region();

        HBox.setHgrow(
                space,
                Priority.ALWAYS
        );


        Button refresh =
                new Button(
                        "⟳  Refresh Location"
                );

        refresh.setPrefHeight(
                38
        );

        refresh.setTextFill(
                Color.WHITE
        );

        refresh.setFont(
                Font.font(
                        "Arial",
                        FontWeight.BOLD,
                        12
                )
        );

        refresh.setStyle(
                "-fx-background-color: #17143B;" +
                "-fx-background-radius: 9;" +
                "-fx-cursor: hand;"
        );


        card.getChildren().addAll(
                icon,
                text,
                space,
                refresh
        );


        return card;
    }


    // =====================================================
    // FILTERS
    // =====================================================

    private HBox createFilters() {

        HBox filters =
                new HBox(10);


        Button all =
                createFilterButton(
                        "All",
                        true
                );


        Button food =
                createFilterButton(
                        "🍱 Food",
                        false
                );


        Button cloth =
                createFilterButton(
                        "👕 Cloth",
                        false
                );


        filters.getChildren().addAll(
                all,
                food,
                cloth
        );


        return filters;
    }


    // =====================================================
    // FILTER BUTTON
    // =====================================================

    private Button createFilterButton(
            String text,
            boolean active) {

        Button button =
                new Button(text);


        button.setPrefHeight(
                38
        );


        button.setPadding(
                new Insets(
                        0,
                        20,
                        0,
                        20
                )
        );


        if (active) {

            button.setStyle(
                    "-fx-background-color: #17143B;" +
                    "-fx-text-fill: white;" +
                    "-fx-background-radius: 20;" +
                    "-fx-cursor: hand;"
            );

        } else {

            button.setStyle(
                    "-fx-background-color: white;" +
                    "-fx-text-fill: #444444;" +
                    "-fx-background-radius: 20;" +
                    "-fx-border-color: #E1E3EA;" +
                    "-fx-border-radius: 20;" +
                    "-fx-cursor: hand;"
            );

        }


        return button;
    }


    // =====================================================
    // NGO CARD
    // =====================================================

    private VBox createNGOCard(
            String name,
            String distance,
            String rating,
            boolean acceptsFood,
            boolean acceptsCloth) {


        VBox card =
                new VBox(10);


        card.setPadding(
                new Insets(20)
        );


        card.setPrefHeight(
                220
        );


        card.setMinHeight(
                220
        );


        card.setStyle(
                "-fx-background-color: white;" +
                "-fx-background-radius: 16;" +
                "-fx-border-color: #E3E5EC;" +
                "-fx-border-radius: 16;"
        );


        // =================================================
        // NGO HEADER
        // =================================================

        HBox ngoHeader =
                new HBox(12);

        ngoHeader.setAlignment(
                Pos.CENTER_LEFT
        );


        StackPane logo =
                new StackPane();

        logo.setPrefSize(
                48,
                48
        );

        logo.setMaxSize(
                48,
                48
        );

        logo.setStyle(
                "-fx-background-color: #EDEBFF;" +
                "-fx-background-radius: 12;"
        );


        Label building =
                new Label("🏢");

        building.setFont(
                Font.font(22)
        );


        logo.getChildren().add(
                building
        );


        VBox ngoInfo =
                new VBox(3);


        Label ngoName =
                new Label(name);

        ngoName.setFont(
                Font.font(
                        "Arial",
                        FontWeight.BOLD,
                        15
                )
        );


        Label location =
                new Label(
                        "📍 Pune"
                );

        location.setTextFill(
                Color.web("#888888")
        );

        location.setFont(
                Font.font(11)
        );


        ngoInfo.getChildren().addAll(
                ngoName,
                location
        );


        ngoHeader.getChildren().addAll(
                logo,
                ngoInfo
        );


        // =================================================
        // RATING + DISTANCE
        // =================================================

        HBox info =
                new HBox(15);


        Label ratingLabel =
                new Label(
                        "⭐ " + rating
                );

        ratingLabel.setTextFill(
                Color.web("#D28A00")
        );

        ratingLabel.setFont(
                Font.font(
                        "Arial",
                        FontWeight.BOLD,
                        12
                )
        );


        Label distanceLabel =
                new Label(
                        "📍 " + distance
                );

        distanceLabel.setTextFill(
                Color.web("#666666")
        );


        info.getChildren().addAll(
                ratingLabel,
                distanceLabel
        );


        // =================================================
        // DONATION TYPES
        // =================================================

        HBox donationTypes =
                new HBox(7);


        if (acceptsFood) {

            donationTypes.getChildren().add(
                    createTypeLabel("Food")
            );

        }


        if (acceptsCloth) {

            donationTypes.getChildren().add(
                    createTypeLabel("Cloth")
            );

        }


        // =================================================
        // SPACE
        // =================================================

        Region cardSpace =
                new Region();

        VBox.setVgrow(
                cardSpace,
                Priority.ALWAYS
        );


        // =================================================
        // DETAILS BUTTON
        // =================================================

        Button details =
                new Button(
                        "View Details  →"
                );


        details.setMaxWidth(
                Double.MAX_VALUE
        );


        details.setPrefHeight(
                38
        );


        details.setTextFill(
                Color.WHITE
        );


        details.setFont(
                Font.font(
                        "Arial",
                        FontWeight.BOLD,
                        12
                )
        );


        details.setStyle(
                "-fx-background-color: #17143B;" +
                "-fx-background-radius: 9;" +
                "-fx-cursor: hand;"
        );


        card.getChildren().addAll(

                ngoHeader,

                info,

                donationTypes,

                cardSpace,

                details
        );


        return card;
    }


    // =====================================================
    // DONATION TYPE
    // =====================================================

    private Label createTypeLabel(
            String type) {


        String icon;

        if (type.equals("Food")) {

            icon = "🍱 ";

        } else {

            icon = "👕 ";

        }


        Label label =
                new Label(
                        icon + type
                );


        label.setTextFill(
                Color.web("#4F46A5")
        );


        label.setFont(
                Font.font(
                        "Arial",
                        FontWeight.BOLD,
                        11
                )
        );


        label.setStyle(
                "-fx-background-color: #F0EFFF;" +
                "-fx-background-radius: 8;" +
                "-fx-padding: 6 9 6 9;"
        );


        return label;
    }


    // =====================================================
    // MAP SECTION
    // =====================================================

    private VBox createMapSection() {

        VBox mapBox =
                new VBox(10);


        Label mapTitle =
                new Label(
                        "NGO Locations"
                );


        mapTitle.setFont(
                Font.font(
                        "Arial",
                        FontWeight.BOLD,
                        18
                )
        );


        StackPane map =
                new StackPane();


        map.setPrefHeight(
                160
        );


        map.setStyle(
                "-fx-background-color: #E7E9EF;" +
                "-fx-background-radius: 16;"
        );


        Label mapText =
                new Label(
                        "🗺️\nNGO Map"
                );


        mapText.setTextFill(
                Color.web("#777777")
        );


        mapText.setFont(
                Font.font(
                        "Arial",
                        FontWeight.BOLD,
                        18
                )
        );


        mapText.setTextAlignment(
                TextAlignment.CENTER
        );


        Label marker1 =
                new Label("📍");

        marker1.setFont(
                Font.font(28)
        );


        marker1.setTranslateX(-180);
        marker1.setTranslateY(-20);


        Label marker2 =
                new Label("📍");

        marker2.setFont(
                Font.font(28)
        );


        marker2.setTranslateX(100);
        marker2.setTranslateY(20);

        Label you =
                new Label("📍 YOU");

        you.setTextFill(
                Color.web("#17143B")
        );


        you.setFont(
                Font.font(
                        "Arial",
                        FontWeight.BOLD,
                        12
                )
        );


        you.setTranslateY(-50);


        map.getChildren().addAll(
                mapText,
                marker1,
                marker2,
                you
        );


        mapBox.getChildren().addAll(
                mapTitle,
                map
        );


        return mapBox;
    }

}