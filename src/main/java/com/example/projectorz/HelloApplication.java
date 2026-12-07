package com.example.projectorz;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.SplitPane;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class HelloApplication extends Application {

    private static final String TOOLBAR_BUTTON_STYLE =
            "-fx-text-fill: black; -fx-font-size: 12px;";
    private static final String FUNCTION_BUTTON_STYLE =
            "-fx-text-fill: black; -fx-font-size: 14px; -fx-background-radius: 0; -fx-border-radius: 0;";

    @Override
    public void start(Stage stage) {
        VBox root = new VBox();

        // Top navigation / menu bar
        HBox toolbar = new HBox(2);
        toolbar.setAlignment(Pos.CENTER_LEFT);
        String[] navLabels = {"File", "Edit", "View", "Display", "Language", "Help"};
        for (String text : navLabels) {
            Button btn = new Button(text);
            btn.setStyle(TOOLBAR_BUTTON_STYLE);
            toolbar.getChildren().add(btn);
        }

        // Quick-action function strip
        HBox functionSettings = new HBox(5);
        functionSettings.setPadding(new Insets(5));
        functionSettings.setAlignment(Pos.CENTER_LEFT);
        String[] fnLabels = {"button1", "button2", "button3", "button4", "button5", "button6", "Settings"};
        for (String text : fnLabels) {
            Button btn = new Button(text);
            btn.setStyle(FUNCTION_BUTTON_STYLE);
            functionSettings.getChildren().add(btn);
        }

        // Main workspace tabs
        TabPane workSpaceTabs = new TabPane();
        workSpaceTabs.setStyle("-fx-tab-min-width: 150px;");
        workSpaceTabs.getTabs().addAll(
                buildBibleTab(),
                buildSlidesTab(),
                buildPicturesTab()
        );
        for (Tab tab : workSpaceTabs.getTabs()) {
            tab.setClosable(false);
        }

        root.getChildren().addAll(toolbar, functionSettings, workSpaceTabs);
        VBox.setVgrow(workSpaceTabs, Priority.ALWAYS);

        Scene scene = new Scene(root);
        scene.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.F11) {
                stage.setFullScreen(!stage.isFullScreen());
            }
        });

        stage.setTitle("ProjectorZ");
        stage.setMaximized(true);
        stage.setScene(scene);
        stage.show();
    }

    public Tab buildBibleTab() {
        Label searchLabel = new Label("Search:");
        TextField searchField = new TextField();
        searchField.setPromptText("Search scripture...");
        HBox.setHgrow(searchField, Priority.ALWAYS);

        ChoiceBox<String> searchChoice = new ChoiceBox<>();
        searchChoice.getItems().addAll("Entire Bible", "Book", "Chapter");
        searchChoice.setValue("Entire Bible");

        Button searchButton = new Button("Search");

        HBox searchBibleHBox = new HBox(10, searchLabel, searchField, searchChoice, searchButton);
        searchBibleHBox.setPadding(new Insets(5));
        searchBibleHBox.setAlignment(Pos.CENTER_LEFT);

        // Book / Chapter / Verse columns
        VBox bookVBox = createBcvColumn("Book:", 200, 200);
        VBox chapterVBox = createBcvColumn("Chapter:", 75, 75);
        VBox verseVBox = createBcvColumn("Verse:", 500, 0);

        HBox bcvHBOX = new HBox(bookVBox, chapterVBox, verseVBox);
        HBox.setHgrow(verseVBox, Priority.ALWAYS);

        // History pane
        ScrollPane historyPane = new ScrollPane();
        historyPane.setPadding(new Insets(5));
        historyPane.setFitToWidth(true);

        SplitPane bcvHistorySplitPane = new SplitPane(bcvHBOX, historyPane);
        bcvHistorySplitPane.setOrientation(Orientation.VERTICAL);
        VBox.setVgrow(bcvHistorySplitPane, Priority.ALWAYS);

        VBox mainBibleContent = new VBox(5, searchBibleHBox, bcvHistorySplitPane);
        mainBibleContent.setPadding(new Insets(0, 5, 5, 5));
        VBox.setVgrow(mainBibleContent, Priority.ALWAYS);

        // Live output preview pane
        Label liveOutputLabel = new Label("Live Output");
        ScrollPane livePane = new ScrollPane();
        livePane.setFitToWidth(true);
        VBox.setVgrow(livePane, Priority.ALWAYS);

        VBox liveContent = new VBox(10, liveOutputLabel, livePane);
        liveContent.setPadding(new Insets(5));
        liveContent.setMinWidth(500);
        liveContent.setMaxWidth(1000);

        SplitPane mainLiveSplitPane = new SplitPane(mainBibleContent, liveContent);

        return new Tab("Bible", mainLiveSplitPane);
    }


    private VBox createBcvColumn(String labelText, double minWidth, double maxWidth) {
        Label label = new Label(labelText);
        TextField filterField = new TextField();

        ScrollPane listPane = new ScrollPane();
        listPane.setFitToWidth(true);
        VBox.setVgrow(listPane, Priority.ALWAYS);

        VBox column = new VBox(8, label, filterField, listPane);
        column.setPadding(new Insets(5));
        column.setMinWidth(minWidth);

        if(maxWidth > 0) {
            column.setMaxWidth(maxWidth);
        }

        return column;
    }

    public Tab buildSlidesTab() {
        VBox slideshowVBox = new VBox(10);
        slideshowVBox.setPadding(new Insets(10));
        return new Tab("Slide Show", slideshowVBox);
    }

    public Tab buildPicturesTab() {
        VBox picturesVBox = new VBox(10);
        picturesVBox.setPadding(new Insets(10));
        return new Tab("Pictures", picturesVBox);
    }
}