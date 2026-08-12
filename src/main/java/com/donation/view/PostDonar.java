package com.donation.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;

public class PostDonar {

    private VBox mainContent;

    public PostDonar() {

        mainContent = new VBox(20);

        mainContent.setPadding(
                new Insets(30)
        );

        mainContent.setStyle(
                "-fx-background-color: #F6F7FB;"
        );

        createPage();
    }


    // =========================================================
    // MAIN PAGE
    // =========================================================

    private void createPage() {

        // =====================================================
        // HEADER
        // =====================================================

        HBox header = new HBox();

        header.setAlignment(
                Pos.CENTER_LEFT
        );

        Label title = new Label(
                "Community Posts"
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


        Region space = new Region();

        HBox.setHgrow(
                space,
                Priority.ALWAYS
        );


        Button createPostButton =
                new Button(
                        "+ Create Post"
                );

        createPostButton.setPrefHeight(42);

        createPostButton.setPrefWidth(140);

        createPostButton.setTextFill(
                Color.WHITE
        );

        createPostButton.setFont(
                Font.font(
                        "Arial",
                        FontWeight.BOLD,
                        13
                )
        );

        createPostButton.setStyle(
                "-fx-background-color: #17143B;" +
                "-fx-background-radius: 10;" +
                "-fx-cursor: hand;"
        );


        createPostButton.setOnAction(e -> {

            showCreatePostDialog();

        });


        header.getChildren().addAll(
                title,
                space,
                createPostButton
        );


        // =====================================================
        // SUBTITLE
        // =====================================================

        Label subtitle = new Label(
                "Share your donation journey with the Shree community."
        );

        subtitle.setFont(
                Font.font(14)
        );

        subtitle.setTextFill(
                Color.web("#777777")
        );


        // =====================================================
        // FEED
        // =====================================================

        VBox feed = new VBox(20);

        feed.setPadding(
                new Insets(5, 80, 30, 80)
        );


        // Example post 1

        feed.getChildren().add(
                createPostCard(
                        "Foodies Restaurant",
                        "Food Donation",
                        "Fresh meals donated for today's community distribution.",
                        null
                )
        );


        // Example post 2

        feed.getChildren().add(
                createPostCard(
                        "Foodies Restaurant",
                        "Cloth Donation",
                        "Clean and useful clothes donated for people in need.",
                        null
                )
        );


        ScrollPane scrollPane =
                new ScrollPane(feed);

        scrollPane.setFitToWidth(true);

        scrollPane.setStyle(
                "-fx-background-color: transparent;" +
                "-fx-background: transparent;"
        );


        VBox.setVgrow(
                scrollPane,
                Priority.ALWAYS
        );


        mainContent.getChildren().addAll(
                header,
                subtitle,
                scrollPane
        );
    }


    // =========================================================
    // CREATE POST DIALOG
    // =========================================================

    private void showCreatePostDialog() {

        Stage stage = new Stage();

        stage.setTitle(
                "Create Post - Shree"
        );


        VBox box = new VBox(15);

        box.setPadding(
                new Insets(25)
        );

        box.setPrefWidth(450);

        box.setStyle(
                "-fx-background-color: white;"
        );


        Label title = new Label(
                "Create New Post"
        );

        title.setFont(
                Font.font(
                        "Arial",
                        FontWeight.BOLD,
                        24
                )
        );

        title.setTextFill(
                Color.web("#17143B")
        );


        // =====================================================
        // CATEGORY
        // =====================================================

        Label categoryLabel =
                new Label("Donation Type");

        categoryLabel.setFont(
                Font.font(
                        "Arial",
                        FontWeight.BOLD,
                        13
                )
        );


        ComboBox<String> category =
                new ComboBox<>();

        category.getItems().addAll(
                "Food Donation",
                "Cloth Donation"
        );

        category.setValue(
                "Food Donation"
        );

        category.setPrefWidth(
                Double.MAX_VALUE
        );


        // =====================================================
        // IMAGE
        // =====================================================

        ImageView imageView =
                new ImageView();

        imageView.setFitWidth(380);

        imageView.setFitHeight(220);

        imageView.setPreserveRatio(true);


        StackPane imageBox =
                new StackPane();

        imageBox.setPrefHeight(220);

        imageBox.setStyle(
                "-fx-background-color: #F1F2F6;" +
                "-fx-background-radius: 15;"
        );


        Label imageText =
                new Label(
                        "📷 No image selected"
                );

        imageText.setTextFill(
                Color.web("#777777")
        );

        imageText.setFont(
                Font.font(14)
        );


        imageBox.getChildren().add(
                imageText
        );


        Button uploadButton =
                new Button(
                        "📷 Choose Image"
                );

        uploadButton.setPrefWidth(150);

        uploadButton.setPrefHeight(40);


        uploadButton.setOnAction(e -> {

            FileChooser fileChooser =
                    new FileChooser();

            fileChooser.setTitle(
                    "Select Donation Image"
            );


            fileChooser.getExtensionFilters()
                    .add(
                            new FileChooser.ExtensionFilter(
                                    "Image Files",
                                    "*.png",
                                    "*.jpg",
                                    "*.jpeg"
                            )
                    );


            File file =
                    fileChooser.showOpenDialog(stage);


            if (file != null) {

                Image image =
                        new Image(
                                file.toURI().toString()
                        );

                imageView.setImage(
                        image
                );


                imageBox.getChildren().clear();

                imageBox.getChildren().add(
                        imageView
                );
            }

        });


        // =====================================================
        // DESCRIPTION
        // =====================================================

        Label descriptionLabel =
                new Label(
                        "Description"
                );

        descriptionLabel.setFont(
                Font.font(
                        "Arial",
                        FontWeight.BOLD,
                        13
                )
        );


        TextArea description =
                new TextArea();

        description.setPromptText(
                "Write something about your donation..."
        );

        description.setWrapText(true);

        description.setPrefRowCount(4);


        // =====================================================
        // POST BUTTON
        // =====================================================

        Button postButton =
                new Button(
                        "Post"
                );

        postButton.setPrefWidth(150);

        postButton.setPrefHeight(42);

        postButton.setTextFill(
                Color.WHITE
        );

        postButton.setFont(
                Font.font(
                        "Arial",
                        FontWeight.BOLD,
                        13
                )
        );

        postButton.setStyle(
                "-fx-background-color: #17143B;" +
                "-fx-background-radius: 10;" +
                "-fx-cursor: hand;"
        );


        postButton.setOnAction(e -> {

            String type =
                    category.getValue();

            String text =
                    description.getText();


            if (text.trim().isEmpty()) {

                Alert alert =
                        new Alert(
                                Alert.AlertType.WARNING
                        );

                alert.setTitle(
                        "Missing Description"
                );

                alert.setHeaderText(null);

                alert.setContentText(
                        "Please write something about your donation."
                );

                alert.showAndWait();

                return;
            }


            // Add new post to feed

            VBox newPost =
                    createPostCard(
                            "Foodies Restaurant",
                            type,
                            text,
                            imageView.getImage()
                    );


            mainContent.getChildren().removeIf(
                    node -> node instanceof ScrollPane
            );


            VBox feed =
                    new VBox(20);

            feed.setPadding(
                    new Insets(5, 80, 30, 80)
            );


            feed.getChildren().add(
                    newPost
            );


            ScrollPane scrollPane =
                    new ScrollPane(feed);

            scrollPane.setFitToWidth(true);

            scrollPane.setStyle(
                    "-fx-background-color: transparent;" +
                    "-fx-background: transparent;"
            );


            VBox.setVgrow(
                    scrollPane,
                    Priority.ALWAYS
            );


            mainContent.getChildren().add(
                    scrollPane
            );


            stage.close();

        });


        box.getChildren().addAll(

                title,

                categoryLabel,
                category,

                imageBox,

                uploadButton,

                descriptionLabel,
                description,

                postButton
        );


        Scene scene =
                new Scene(
                        box,
                        500,
                        650
                );

        stage.setScene(scene);

        stage.show();
    }


    // =========================================================
    // POST CARD
    // =========================================================

    private VBox createPostCard(
            String userName,
            String category,
            String description,
            Image image
    ) {


        VBox card =
                new VBox(12);

        card.setPadding(
                new Insets(20)
        );

        card.setMaxWidth(
                750
        );

        card.setStyle(
                "-fx-background-color: white;" +
                "-fx-background-radius: 18;" +
                "-fx-border-color: #E5E7EB;" +
                "-fx-border-radius: 18;"
        );


        // =====================================================
        // USER HEADER
        // =====================================================

        HBox userHeader =
                new HBox(12);

        userHeader.setAlignment(
                Pos.CENTER_LEFT
        );


        Label profile =
                new Label("👤");

        profile.setFont(
                Font.font(25)
        );


        VBox userInfo =
                new VBox(3);


        Label name =
                new Label(userName);

        name.setFont(
                Font.font(
                        "Arial",
                        FontWeight.BOLD,
                        14
                )
        );

        name.setTextFill(
                Color.web("#17143B")
        );


        Label type =
                new Label(category);

        type.setFont(
                Font.font(11)
        );

        type.setTextFill(
                Color.web("#777777")
        );


        userInfo.getChildren().addAll(
                name,
                type
        );


        Region space =
                new Region();

        HBox.setHgrow(
                space,
                Priority.ALWAYS
        );


        Label menu =
                new Label("•••");

        menu.setFont(
                Font.font(18)
        );
        Button deleteButton = new Button("🗑");

deleteButton.setStyle(
        "-fx-background-color: transparent;" +
        "-fx-text-fill: #D32F2F;" +
        "-fx-cursor: hand;"
);


        userHeader.getChildren().addAll(
                profile,
                userInfo,
                space,
                menu,
                deleteButton
        );


        // =====================================================
        // IMAGE
        // =====================================================

        StackPane postImageBox =
                new StackPane();

        postImageBox.setPrefHeight(300);

        postImageBox.setStyle(
                "-fx-background-color: #F1F2F6;" +
                "-fx-background-radius: 12;"
        );


        if (image != null) {

            ImageView imageView =
                    new ImageView(image);

            imageView.setFitWidth(680);

            imageView.setFitHeight(300);

            imageView.setPreserveRatio(true);

            postImageBox.getChildren().add(
                    imageView
            );

        } else {

            Label placeholder =
                    new Label(
                            category.equals("Food Donation")
                                    ? "🍱 Food Donation"
                                    : "👕 Cloth Donation"
                    );

            placeholder.setFont(
                    Font.font(25)
            );

            placeholder.setTextFill(
                    Color.web("#777777")
            );

            postImageBox.getChildren().add(
                    placeholder
            );
        }


        // =====================================================
        // LIKE & COMMENT
        // =====================================================

        HBox actions =
                new HBox(15);

        actions.setAlignment(
                Pos.CENTER_LEFT
        );


        Button likeButton =
                new Button(
                        "♡ Like"
                );

        Button commentButton =
                new Button(
                        "💬 Comment"
                );


        styleActionButton(
                likeButton
        );

        styleActionButton(
                commentButton
        );


        Label likeCount =
                new Label(
                        "0 Likes"
                );

        likeCount.setTextFill(
                Color.web("#555555")
        );


        likeButton.setOnAction(e -> {

            if (likeButton.getText().equals("♡ Like")) {

                likeButton.setText(
                        "♥ Liked"
                );

                likeCount.setText(
                        "1 Like"
                );

            } else {

                likeButton.setText(
                        "♡ Like"
                );

                likeCount.setText(
                        "0 Likes"
                );
            }

        });


        actions.getChildren().addAll(
                likeButton,
                commentButton,
                likeCount
        );


        // =====================================================
        // DESCRIPTION
        // =====================================================

        Label postDescription =
                new Label(description);

        postDescription.setWrapText(true);

        postDescription.setFont(
                Font.font(
                        "Arial",
                        14
                )
        );

        postDescription.setTextFill(
                Color.web("#444444")
        );


        // =====================================================
        // COMMENT AREA
        // =====================================================

        VBox comments =
                new VBox(8);


        TextField commentField =
                new TextField();

        commentField.setPromptText(
                "Write a comment..."
        );


        Button sendComment =
                new Button(
                        "Post"
                );


        sendComment.setStyle(
                "-fx-background-color: #17143B;" +
                "-fx-text-fill: white;" +
                "-fx-background-radius: 8;" +
                "-fx-cursor: hand;"
        );


        HBox commentBox =
                new HBox(
                        8,
                        commentField,
                        sendComment
                );


        HBox.setHgrow(
                commentField,
                Priority.ALWAYS
        );


        sendComment.setOnAction(e -> {

            String comment =
                    commentField.getText().trim();


            if (!comment.isEmpty()) {

                Label newComment =
                        new Label(
                                "👤 You: " + comment
                        );

                newComment.setWrapText(true);

                newComment.setTextFill(
                        Color.web("#555555")
                );


                comments.getChildren().add(
                        newComment
                );


                commentField.clear();
            }

        });


        commentButton.setOnAction(e -> {

            commentField.requestFocus();

        });

        deleteButton.setOnAction(e -> {

    Alert alert = new Alert(
            Alert.AlertType.CONFIRMATION
    );

    alert.setTitle("Delete Post");
    alert.setHeaderText("Delete this post?");
    alert.setContentText(
            "Are you sure you want to delete this post?"
    );

    if (alert.showAndWait().get()
            == ButtonType.OK) {

        VBox parent =
                (VBox) card.getParent();

        if (parent != null) {
            parent.getChildren().remove(card);
        }
    }
});


        card.getChildren().addAll(

                userHeader,

                postImageBox,

                actions,

                postDescription,

                comments,

                commentBox
        );


        return card;
    }


    // =========================================================
    // ACTION BUTTON STYLE
    // =========================================================

    private void styleActionButton(
            Button button
    ) {

        button.setStyle(
                "-fx-background-color: transparent;" +
                "-fx-border-color: #E5E7EB;" +
                "-fx-border-radius: 8;" +
                "-fx-background-radius: 8;" +
                "-fx-cursor: hand;"
        );

    }


    // =========================================================
    // GET VIEW
    // =========================================================

    public VBox getView() {

        return mainContent;

    }
}