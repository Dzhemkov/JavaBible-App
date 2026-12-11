package com.example.projectorz;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.InputStream;
import java.util.Arrays;
import java.util.Scanner;

public class HelloApplication extends Application {

    private static final String TOOLBAR_BUTTON_STYLE =
            "-fx-text-fill: black; -fx-font-size: 12px;";
    private static final String FUNCTION_BUTTON_STYLE =
            "-fx-text-fill: black; -fx-font-size: 14px; -fx-background-radius: 0; -fx-border-radius: 0;";

    //Main
    private VBox root;

    private HBox toolbar;
    private Button fileButton;
    private Button editButton;
    private Button viewButton;
    private Button displayButton;
    private Button languageButton;
    private Button helpButton;

    private HBox functionSettings;
    private Button button1;
    private Button button2;
    private Button button3;
    private Button button4;
    private Button button5;
    private Button button6;
    private Button Settings;

    private TabPane workSpaceTabs;

    private Scene mainScene;

    //Bible Tab
    private TextField searchField;
    private ChoiceBox<String> searchChoice;
    private Button searchButton;
    private HBox searchBibleHBox;
    private VBox bookVBox;
    private VBox chapterVBox;
    private VBox verseVBox;
    private HBox bcvHBOX;
    private ScrollPane historyPane;
    private SplitPane bcvHistorySplitPane;
    private VBox mainBibleContent;
    private Label liveOutputLabel;
    private ScrollPane livePane;
    private VBox liveContent;
    private SplitPane mainLiveSplitPane;

    private String pathToBible;

    private ScrollPane bookPane;
    private ScrollPane chapterPane;
    private ScrollPane versePane;

    private VBox bookList;
    private VBox chapterList;
    private VBox verseList;
    private VBox liveList;
    private VBox historyList;

    private VBox historyVerseList;

    //
    //Pictures Tab

    @Override
    public void start(Stage stage) {
        root = new VBox();

        // Top navigation / menu bar
        toolbar = createNavButtons();


        // Quick-action function strip
        functionSettings = createQuickActionButtons();

        // Main workspace tabs
        workSpaceTabs = new TabPane();
        workSpaceTabs.setStyle("-fx-tab-min-width: 150px;");
        workSpaceTabs.getTabs().addAll(buildBibleTab(), buildSlidesTab(), buildPicturesTab());

        for (Tab tab : workSpaceTabs.getTabs()) {
            tab.setClosable(false);
        }

        root.getChildren().addAll(toolbar, functionSettings, workSpaceTabs);
        VBox.setVgrow(workSpaceTabs, Priority.ALWAYS);

        mainScene = new Scene(root);
        mainScene.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.F11) {
                stage.setFullScreen(!stage.isFullScreen());
            }
        });

        stage.setTitle("ProjectorZ");
        stage.setMaximized(true);
        stage.setScene(mainScene);
        stage.show();

        readBible("nkjv");

        //addFunctionality(); //to the textfields
    }

    public Tab buildBibleTab() {
        Label searchLabel = new Label("Search:");
        searchField = new TextField();
        HBox.setHgrow(searchField, Priority.ALWAYS);

        searchChoice = new ChoiceBox<>();
        searchChoice.getItems().addAll("Entire Bible", "Book", "Chapter");
        searchChoice.setValue("Entire Bible");

        searchButton = new Button("Search");

        searchBibleHBox = new HBox(10, searchLabel, searchField, searchChoice, searchButton);
        searchBibleHBox.setPadding(new Insets(5));
        searchBibleHBox.setAlignment(Pos.CENTER_LEFT);

        // Book / Chapter / Verse columns
        bookVBox = createBcvColumn("Book:", 200, 200);
        chapterVBox = createBcvColumn("Chapter:", 75, 75);
        verseVBox = createBcvColumn("Verse:", 500, 0);

        bcvHBOX = new HBox(bookVBox, chapterVBox, verseVBox);
        HBox.setHgrow(verseVBox, Priority.ALWAYS);

        // History pane
        historyPane = new ScrollPane();
        historyPane.setPadding(new Insets(5));
        historyPane.setFitToWidth(true);

        bcvHistorySplitPane = new SplitPane(bcvHBOX, historyPane);
        bcvHistorySplitPane.setOrientation(Orientation.VERTICAL);
        VBox.setVgrow(bcvHistorySplitPane, Priority.ALWAYS);

        mainBibleContent = new VBox(5, searchBibleHBox, bcvHistorySplitPane);
        mainBibleContent.setPadding(new Insets(0, 5, 5, 5));
        VBox.setVgrow(mainBibleContent, Priority.ALWAYS);

        // Live output preview pane
        liveOutputLabel = new Label("Live Output");
        livePane = new ScrollPane();
        livePane.setFitToWidth(true);
        VBox.setVgrow(livePane, Priority.ALWAYS);

        liveContent = new VBox(10, liveOutputLabel, livePane);
        liveContent.setPadding(new Insets(5));
        liveContent.setMinWidth(500);
        liveContent.setMaxWidth(1000);

        mainLiveSplitPane = new SplitPane(mainBibleContent, liveContent);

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

    public HBox createNavButtons(){

        HBox navHBox = new HBox(2);
        navHBox.setAlignment(Pos.CENTER_LEFT);

        fileButton = new Button("File");
        editButton = new Button("Edit");
        viewButton = new Button("View");
        displayButton = new Button("Display");
        languageButton = new Button("Language");
        helpButton = new Button("Help");

        fileButton.setStyle(TOOLBAR_BUTTON_STYLE);
        editButton.setStyle(TOOLBAR_BUTTON_STYLE);
        viewButton.setStyle(TOOLBAR_BUTTON_STYLE);
        displayButton.setStyle(TOOLBAR_BUTTON_STYLE);
        languageButton.setStyle(TOOLBAR_BUTTON_STYLE);
        helpButton.setStyle(TOOLBAR_BUTTON_STYLE);

        navHBox.getChildren().addAll(fileButton, editButton, viewButton, displayButton, languageButton, helpButton);

        return navHBox;
    }

    public HBox createQuickActionButtons(){

        HBox QAHBox = new HBox(5);
        QAHBox.setPadding(new Insets(5));
        QAHBox.setAlignment(Pos.CENTER_LEFT);

        button1 = new Button("button1");
        button2 = new Button("button2");
        button3 = new Button("button3");
        button4 = new Button("button4");
        button5 = new Button("button5");
        button6 = new Button("button6");
        Settings = new Button("Settings");

        button1.setStyle(FUNCTION_BUTTON_STYLE);
        button2.setStyle(FUNCTION_BUTTON_STYLE);
        button3.setStyle(FUNCTION_BUTTON_STYLE);
        button4.setStyle(FUNCTION_BUTTON_STYLE);
        button5.setStyle(FUNCTION_BUTTON_STYLE);
        button6.setStyle(FUNCTION_BUTTON_STYLE);
        Settings.setStyle(FUNCTION_BUTTON_STYLE);

        QAHBox.getChildren().addAll(button1, button2, button3, button4, button5, button6, Settings);

        return QAHBox;
    }

    public void readBible(String version){

        bookPane = (ScrollPane) bookVBox.getChildren().get(2);
        chapterPane = (ScrollPane) chapterVBox.getChildren().get(2);
        versePane = (ScrollPane) verseVBox.getChildren().get(2);

        bookList = new VBox(5);
        chapterList = new VBox(5);
        verseList = new VBox(5);
        liveList = new VBox(5);
        historyList = new VBox(5);

        bookPane.setContent(bookList);
        chapterPane.setContent(chapterList);
        versePane.setContent(verseList);
        livePane.setContent(liveList);
        historyPane.setContent(historyList);

        historyList.heightProperty().addListener((obs, oldHeight, newHeight) -> {
            historyPane.setVvalue(1.0);
        });

        pathToBible = "/com/example/projectorz/bible_versions/" + version + ".spb";
        InputStream input = getClass().getResourceAsStream(pathToBible);

        if (input == null) {
            System.out.println("File not found!");
            return;
        }

        try (Scanner myReader = new Scanner(input)) {
            Button firstBookButton = null;
            while (myReader.hasNextLine()) {
                String data = myReader.nextLine();

                if (data.startsWith("##") || data.isBlank()) {
                    continue;
                }

                String[] parts = data.split("\\t");

                if (parts.length < 3) {
                    continue;
                }

                String bookName = parts[1].trim();
                int chapterCount = Integer.parseInt(parts[2].trim());
                int bookNumber = Integer.parseInt(parts[0].trim());

                Button bookButton = new Button(bookName);
                bookButton.setMaxWidth(Double.MAX_VALUE);

                styleBibleButton(bookButton);//////////////////

                bookList.getChildren().add(bookButton);

                if (firstBookButton == null) {
                    firstBookButton = bookButton;
                }

                //--------------------------------------------------------------- Book Button Action ---------------------------------------------------------------
                bookButton.setOnAction(event -> {

                    chapterList.getChildren().clear();
                    verseList.getChildren().clear();

                    selectBibleButton(bookButton, bookList);

                    Button firstChapterButton = null;

                    for (int i = 1; i <= chapterCount; i++) {
                        int chapterNumber = i;

                        Button chapterButton = new Button(String.valueOf(i));
                        chapterButton.setMaxWidth(Double.MAX_VALUE);

                        styleBibleButton(chapterButton);/////////////////

                        chapterList.getChildren().add(chapterButton);

                        if (firstChapterButton == null) {
                            firstChapterButton = chapterButton;
                        }

                        //--------------------------------------------------------------- Chapter Button Action ---------------------------------------------------------------
                        chapterButton.setOnAction(event1 -> {
                            verseList.getChildren().clear();

                            selectBibleButton(chapterButton, chapterList);

                            try (Scanner scanner = new Scanner(getClass().getResourceAsStream(pathToBible))) {

                                while (scanner.hasNextLine()) {
                                    String line = scanner.nextLine();

                                    if (!line.startsWith("B")) {
                                        continue;
                                    }

                                    String[] verseData = line.split("\\t", 5);

                                    int verseBook = Integer.parseInt(verseData[1]);
                                    int verseChapter = Integer.parseInt(verseData[2]);
                                    int verseNumber = Integer.parseInt(verseData[3]);

                                    String verseText = verseData[4];

                                    if (verseBook == bookNumber && verseChapter == chapterNumber) {
                                        Button verseButton = new Button(verseNumber + ". " + verseText);
                                        styleBibleButton(verseButton);

                                        verseList.getChildren().add(verseButton);

                                        //--------------------------------------------------------------- Verse Button Action ---------------------------------------------------------------
                                        verseButton.setOnMouseClicked(event2 -> {
                                            if(event2.getClickCount() == 1){
                                                selectBibleButton(verseButton, verseList);
                                            }
                                            if (event2.getClickCount() == 2) {
                                                doubleClickVerse(verseButton, bookName, bookNumber, chapterNumber);


                                            }
                                        });
                                    }
                                }

                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        });
                    }
                    if (firstChapterButton != null) {
                        firstChapterButton.fire();
                    }
                });

                if (parts[0].equals("66")){
                    break;
                }
            }
            if (firstBookButton != null) {
                firstBookButton.fire();
            }
        }

    }

    private void doubleClickVerse(Button clickedButton, String book, int book_num, int chapter){
        selectBibleButton(clickedButton, verseList);

        liveOutputLabel.setText(book + " " + chapter);

        populateHistoryPane(clickedButton, book, book_num, chapter);

        liveList.getChildren().clear();

        for (Node node : verseList.getChildren()) {

            if (node instanceof Button chapterVerse) {

                Button liveVerse = new Button(chapterVerse.getText());
                liveVerse.setMaxWidth(Double.MAX_VALUE);
                styleBibleButton(liveVerse);

                liveList.getChildren().add(liveVerse);

                // Highlight the verse that was originally clicked
                if (chapterVerse == clickedButton) {
                    selectBibleButton(liveVerse, liveList);
                }

                //--------------------------------------------------------------- Live Verse Button Action ---------------------------------------------------------------
                setLiveVerseAction(liveVerse, chapterVerse, book, book_num, chapter);
            }
        }
    }

    private void setLiveVerseAction(Button liveVerse, Button chapterVerse, String book, int book_num, int chapter){
        liveVerse.setOnAction(event3 -> {
            selectBibleButton(liveVerse, liveList);
            selectBibleButton(chapterVerse, verseList);

            populateHistoryPane(liveVerse, book, book_num, chapter);

        });
    }

    private void populateHistoryPane(Button liveVerse, String book, int book_num, int chapter){
        String[] verse = liveVerse.getText().split("\\s", 2);

        Button historyVerse = new Button(book + " " + chapter + ":" + verse[0].replace(".", "") + " " + verse[1]);
        styleBibleButton(historyVerse);

        if(historyList.getChildren().isEmpty() || !((Button)historyList.getChildren().getLast()).getText().equals(historyVerse.getText())){
            historyList.getChildren().add(historyVerse);

            Platform.runLater(() -> {
                historyPane.setVvalue(1.0);
            });

            historyVerse.setOnMouseClicked(event -> {
                if (event.getClickCount() == 1) {
                    selectBibleButton(historyVerse, historyList);
                }
                if (event.getClickCount() == 2) {

                    makeHistoryVerseList(historyVerse);

                    //doubleClickVerse(liveVerse, book, book_num, chapter);


                }
            });
        }
    }

    private void makeHistoryVerseList(Button historyVerse){

        String historyText = historyVerse.getText();

        String bookName = null;
        int bookNumber = -1;

        // Find the matching book name and number
        for (int i = 0; i < bookList.getChildren().size(); i++) {

            Button button = (Button) bookList.getChildren().get(i);

            if (historyText.startsWith(button.getText() + " ")) {
                bookName = button.getText();
                bookNumber = i + 1;
                break;
            }
        }

        if (bookNumber == -1) return;

        String referenceText = historyText.substring(bookName.length()).trim();

        String[] parts = referenceText.split("\\s+", 2);
        String[] reference = parts[0].split(":");

        int chapterNumber = Integer.parseInt(reference[0]);
        int selectedVerse = Integer.parseInt(reference[1]);

        liveOutputLabel.setText(bookName + " " + chapterNumber);

        liveList.getChildren().clear();

        try(Scanner scanner = new Scanner(getClass().getResourceAsStream(pathToBible))){
            while(scanner.hasNextLine()){
                String line = scanner.nextLine();

                if (!line.startsWith("B")) continue;

                String[] verseData = line.split("\\t", 5);

                int verseBook = Integer.parseInt(verseData[1]);
                int verseChapter = Integer.parseInt(verseData[2]);
                int verseNumber = Integer.parseInt(verseData[3]);

                String verseText = verseData[4];

                if (verseBook == bookNumber && verseChapter == chapterNumber) {
                    Button liveVerse = new Button(verseNumber + ". " + verseText);

                    styleBibleButton(liveVerse);

                    liveList.getChildren().add(liveVerse);

                    if (verseNumber == selectedVerse) {
                        selectBibleButton(liveVerse, liveList);
                    }

                    setLiveVerseAction(liveVerse, historyVerse, bookName, bookNumber, chapterNumber);
                }
            }
        }catch (Exception e) {
            e.printStackTrace();
        }

    }

    private void selectBibleButton(Button selected, VBox container) {

        for (Node node : container.getChildren()) {
            if (node instanceof Button button) {
                button.setStyle(
                    "-fx-background-color: transparent;" +
                    "-fx-background-radius: 0;" +
                    "-fx-border-color: transparent;" +
                    "-fx-padding: 2 8;" +
                    "-fx-alignment: CENTER_LEFT;" +
                    "-fx-font-size: 14px;" +
                    "-fx-cursor: hand;"
                );
            }
        }

        selected.setStyle(
            "-fx-background-color: #d6e5f7;" +
            "-fx-background-radius: 0;" +
            "-fx-text-fill: #172b45;" +
            "-fx-padding: 2 8;" +
            "-fx-alignment: CENTER_LEFT;" +
            "-fx-font-size: 14px;" +
            "-fx-cursor: hand;"
        );
    }

    private void styleBibleButton(Button button) {

        button.setMaxWidth(Double.MAX_VALUE);
        button.setMinHeight(30);
        button.setFocusTraversable(false);
        button.setWrapText(true);

        button.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-background-radius: 0;" +
            "-fx-border-color: transparent;" +
            "-fx-padding: 2 8;" +
            "-fx-alignment: CENTER_LEFT;" +
            "-fx-font-size: 14px;" +
            "-fx-cursor: hand;"
        );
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