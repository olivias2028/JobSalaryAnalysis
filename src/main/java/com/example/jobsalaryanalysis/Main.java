package com.example.jobsalaryanalysis;

import javafx.animation.FadeTransition;
import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

// ControlsFX Autocomplete Import
import org.controlsfx.control.textfield.TextFields;

public class Main extends Application {

    private Stage window;
    private Scene homeScene, performanceScene, comparisonScene, predictionScene;
    private List<String> validJobTitles = new ArrayList<>();

    // ------------------------------------------------------------------------
    // MACARON & DIGITAL SCRAPBOOK STYLE DESIGN CONSTANTS
    // ------------------------------------------------------------------------
    private final String CANVAS_BG = "-fx-background-color: #fdfbf7;";
    private final String SCRAPBOOK_SIDEBAR = "-fx-background-color: #f3e8ee;"; // Home page soft pink #1
    private final String CARD_STYLE = "-fx-background-color: #ffffff; -fx-background-radius: 16px; -fx-border-color: #eae3d8; -fx-border-radius: 16px; -fx-border-width: 1px; -fx-effect: dropshadow(three-pass-box, rgba(180, 160, 140, 0.08), 12, 0, 0, 4);";

    private final String MAIN_TITLE = "-fx-font-family: 'Quicksand', 'Segoe UI', sans-serif; -fx-font-size: 26px; -fx-font-weight: 700; -fx-text-fill: #4a3f35;";
    private final String SECTION_TITLE = "-fx-font-family: 'Segoe UI', sans-serif; -fx-font-size: 18px; -fx-font-weight: 600; -fx-text-fill: #5c4e43; -fx-padding: 0 0 5 0;";
    private final String BODY_TEXT = "-fx-font-family: 'Segoe UI', sans-serif; -fx-font-size: 17px; -fx-text-fill: #6d6053; -fx-line-spacing: 5px;";

    // ✨ INCREASED FONT SIZE FOR OUTPUT RESULTS IN FIRST AND THIRD PAGE
    private final String OUTPUT_RESULT_TEXT = "-fx-font-family: 'Segoe UI', sans-serif; -fx-font-size: 20px; -fx-text-fill: #4a3f35; -fx-line-spacing: 8px; -fx-font-weight: bold;";

    private final String LABEL_STYLE = "-fx-font-family: 'Segoe UI', sans-serif; -fx-font-size: 17px; -fx-font-weight: 600; -fx-text-fill: #8c7e70;";
    private final String INPUT_STYLE = "-fx-background-color: #ffffff; -fx-background-radius: 10px; -fx-text-fill: #4a3f35; -fx-font-size: 13px; -fx-padding: 10px; -fx-border-color: #dfd7cc; -fx-border-radius: 10px; -fx-prompt-text-fill: #b3a89b;";

    // Home page pink tones (#f3e8ee / #6e5564 text accent)
    private final String PRIMARY_BTN = "-fx-background-color: #f3e8ee; -fx-background-radius: 16px; -fx-text-fill: #6e5564; -fx-font-weight: bold; -fx-font-size: 13px; -fx-cursor: hand; -fx-padding: 12px 24px; -fx-effect: dropshadow(three-pass-box, rgba(243, 232, 238, 0.5), 8, 0, 0, 2); -fx-border-color: #eae3d8; -fx-border-radius: 16px;";
    private final String PRIMARY_BTN_HOVER = "-fx-background-color: #e8dae2; -fx-background-radius: 16px; -fx-text-fill: #533f4b; -fx-font-weight: bold; -fx-font-size: 13px; -fx-cursor: hand; -fx-padding: 12px 24px; -fx-border-color: #dfd2da; -fx-border-radius: 16px;";

    // ✨ MATCHED NAV CARDS TO USE THE SIDEBAR BRAND PINK/PURPLE TEXT ACCENT (#6e5564)
    private final String NAV_CARD = "-fx-background-color: #ffffff; -fx-background-radius: 16px; -fx-text-fill: #6e5564; -fx-font-weight: 900; -fx-font-family: 'Quicksand'; -fx-font-size: 18px; -fx-cursor: hand; -fx-padding: 20px; -fx-alignment: center-left; -fx-border-color: #eae3d8; -fx-border-radius: 16px; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.02), 5, 0, 0, 2);";
    private final String NAV_CARD_HOVER = "-fx-background-color: #fff9f2; -fx-background-radius: 16px; -fx-text-fill: #6e5564; -fx-font-weight: 900; -fx-font-family: 'Quicksand'; -fx-font-size: 18px; -fx-cursor: hand; -fx-padding: 20px; -fx-alignment: center-left; -fx-border-color: #f3e8ee; -fx-border-radius: 16px;";

    private final String BACK_BTN = "-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-text-fill: #8c7e70; -fx-font-weight: 600; -fx-font-size: 12px; -fx-cursor: hand; -fx-padding: 8px 16px; -fx-border-color: #dfd7cc; -fx-border-radius: 12px;";
    private final String BACK_BTN_HOVER = "-fx-background-color: #f7f4ef; -fx-background-radius: 12px; -fx-text-fill: #4a3f35; -fx-font-weight: 600; -fx-font-size: 12px; -fx-cursor: hand; -fx-padding: 8px 16px; -fx-border-color: #b3a89b; -fx-border-radius: 12px;";

    // ✨ QUIT SYSTEM STYLE CONSTANTS
    private final String QUIT_BTN = "-fx-background-color: #ffffff; -fx-background-radius: 12px; -fx-text-fill: #ba4a4a; -fx-font-weight: 600; -fx-font-size: 12px; -fx-cursor: hand; -fx-padding: 8px 16px; -fx-border-color: #eebbaf; -fx-border-radius: 12px;";
    private final String QUIT_BTN_HOVER = "-fx-background-color: #fdf2f0; -fx-background-radius: 12px; -fx-text-fill: #a63232; -fx-font-weight: 600; -fx-font-size: 12px; -fx-cursor: hand; -fx-padding: 8px 16px; -fx-border-color: #ba4a4a; -fx-border-radius: 12px;";

    private final String CHART_STYLE_SHEET = "data:text/css," +
            ".chart { -fx-padding: 10px; }\n" +
            ".chart-title { -fx-text-fill: #4a3f35; -fx-font-size: 16px; -fx-font-weight: bold; -fx-alignment: center; }\n" +
            ".axis-label { -fx-text-fill: #4a3f35; -fx-font-size: 14px; -fx-font-weight: bold; }\n" +
            ".axis { -fx-tick-label-fill: #4a3f35; -fx-tick-label-font-size: 12px; -fx-tick-label-font-weight: bold; }\n" +
            ".chart-plot-background { -fx-background-color: #fdfbf7; }\n" +
            ".chart-vertical-grid-lines { -fx-stroke: #eae3d8; -fx-stroke-dash-array: 3 3; }\n" +
            ".chart-horizontal-grid-lines { -fx-stroke: #eae3d8; -fx-stroke-dash-array: 3 3; }\n" +
            ".default-color0.chart-bar { -fx-bar-fill: #f3e8ee; -fx-background-radius: 8px 8px 0 0; -fx-border-color: #dfd2da; }\n" +
            ".default-color1.chart-bar { -fx-bar-fill: #e8dae2; -fx-background-radius: 8px 8px 0 0; -fx-border-color: #d7c5ce; }";

    @Override
    public void start(Stage primaryStage) {
        window = primaryStage;
        window.setTitle("Job Salary Analysis");

        validJobTitles = fetchAllJobTitles();

        initHomeScene();
        initPerformanceScene();
        initComparisonScene();
        initPredictionScene();

        window.setScene(homeScene);
        window.show();
    }

    private void transitionToScene(Scene targetScene) {
        window.setScene(targetScene);
        FadeTransition ft = new FadeTransition(Duration.millis(400), targetScene.getRoot());
        ft.setFromValue(0.0);
        ft.setToValue(1.0);
        ft.play();
    }

    private List<String> fetchAllJobTitles() {
        List<String> jobs = new ArrayList<>();
        try (Connection conn = DatabaseConnector.getConnection()) {
            if (conn != null) {
                try (Statement stmt = conn.createStatement()) {
                    ResultSet rs = stmt.executeQuery("SELECT DISTINCT job_title FROM my_table WHERE job_title IS NOT NULL");
                    while (rs.next()) {
                        jobs.add(rs.getString("job_title"));
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("⚠️ Cache skip: " + e.getMessage());
        }
        return jobs;
    }

    private void bindButtonAnimations(Button btn, String base, String hover) {
        btn.setStyle(base);
        btn.setOnMouseEntered(e -> btn.setStyle(hover));
        btn.setOnMouseExited(e -> btn.setStyle(base));
    }

    // ------------------------------------------------------------------------
    // 1. HOME SCREEN
    // ------------------------------------------------------------------------
    private void initHomeScene() {
        VBox leftVisualPane = new VBox(20);
        leftVisualPane.setStyle(SCRAPBOOK_SIDEBAR);
        leftVisualPane.setPadding(new Insets(45));
        leftVisualPane.setAlignment(Pos.TOP_LEFT);
        leftVisualPane.setPrefWidth(300);

        Label brandLabel = new Label("job salary\nanalysis!");
        brandLabel.setStyle("-fx-font-family: 'Quicksand', sans-serif; -fx-font-size: 40px; -fx-font-weight: 700; -fx-text-fill: #6e5564; -fx-line-spacing: 2px;");

        Label brandSub = new Label("Welcome! Explore STEM-based job performance, compare statistics, and predict future trends on your digital notebook.");
        brandSub.setStyle("-fx-font-family: 'Segoe UI', sans-serif; -fx-font-size: 16px; -fx-text-fill: #8a7380; -fx-line-spacing: 4px; -fx-wrap-text: true;");

        // Growing spacer container to force quit button downward cleanly
        Label verticalSpacer = new Label();
        VBox.setVgrow(verticalSpacer, Priority.ALWAYS);

        // ✨ QUIT INTERFACE ACTION BUTTON FOR HOME PAGE
        Button btnHomeQuit = new Button("✕ Quit System");
        bindButtonAnimations(btnHomeQuit, QUIT_BTN, QUIT_BTN_HOVER);
        btnHomeQuit.setOnAction(e -> window.close());

        leftVisualPane.getChildren().addAll(brandLabel, brandSub, verticalSpacer, btnHomeQuit);

        VBox rightMenuPane = new VBox(20);
        rightMenuPane.setPadding(new Insets(50, 40, 40, 40));
        rightMenuPane.setStyle(CANVAS_BG);
        rightMenuPane.setAlignment(Pos.TOP_LEFT);
        HBox.setHgrow(rightMenuPane, Priority.ALWAYS);

        Label workspaceHeading = new Label("Learn more about STEM jobs!");
        workspaceHeading.setStyle(MAIN_TITLE);

        VBox buttonGridStack = new VBox(30);
        Button navBtn1 = new Button("🎨   01  /  Current Performance of Job");
        Button navBtn2 = new Button("📊   02  /  Comparison Between two Jobs");
        Button navBtn3 = new Button("📈   03  /  Predict Future Performance!");

        navBtn1.setMaxWidth(Double.MAX_VALUE);
        navBtn2.setMaxWidth(Double.MAX_VALUE);
        navBtn3.setMaxWidth(Double.MAX_VALUE);

        bindButtonAnimations(navBtn1, NAV_CARD, NAV_CARD_HOVER);
        bindButtonAnimations(navBtn2, NAV_CARD, NAV_CARD_HOVER);
        bindButtonAnimations(navBtn3, NAV_CARD, NAV_CARD_HOVER);

        navBtn1.setOnAction(e -> transitionToScene(performanceScene));
        navBtn2.setOnAction(e -> transitionToScene(comparisonScene));
        navBtn3.setOnAction(e -> transitionToScene(predictionScene));

        buttonGridStack.getChildren().addAll(navBtn1, navBtn2, navBtn3);
        rightMenuPane.getChildren().addAll(workspaceHeading, buttonGridStack);

        HBox structuralRoot = new HBox(leftVisualPane, rightMenuPane);
        homeScene = new Scene(structuralRoot, 850, 580);
    }

    // ------------------------------------------------------------------------
    // HEADER WRAPPER - SPACED NAVIGATION CONTROLS (INCLUDES QUIT ACTION)
    // ------------------------------------------------------------------------
    private VBox createBaseWorkspaceWrapper(String titleString, HBox interfaceContentLayout) {
        VBox canvasStackWrapper = new VBox(24);
        canvasStackWrapper.setPadding(new Insets(35));
        canvasStackWrapper.setStyle(CANVAS_BG);

        HBox upperNavBar = new HBox(12);
        upperNavBar.setAlignment(Pos.CENTER_LEFT);

        Label sectionHeaderTitle = new Label(titleString);
        sectionHeaderTitle.setStyle(MAIN_TITLE);

        Button btnBackHome = new Button("← Back to Notebook");
        bindButtonAnimations(btnBackHome, BACK_BTN, BACK_BTN_HOVER);
        btnBackHome.setOnAction(e -> transitionToScene(homeScene));

        // ✨ GLOBAL RUNTIME CLOSURE INSTANCE IN NAVIGATION BAR FOR SUB-PAGES
        Button btnGlobalQuit = new Button("✕ Quit");
        bindButtonAnimations(btnGlobalQuit, QUIT_BTN, QUIT_BTN_HOVER);
        btnGlobalQuit.setOnAction(e -> window.close());

        Label fillerSpacer = new Label();
        HBox.setHgrow(fillerSpacer, Priority.ALWAYS);

        upperNavBar.getChildren().addAll(sectionHeaderTitle, fillerSpacer, btnBackHome, btnGlobalQuit);
        HBox.setMargin(btnBackHome, new Insets(0, 5, 0, 40));

        VBox.setVgrow(interfaceContentLayout, Priority.ALWAYS);
        canvasStackWrapper.getChildren().addAll(upperNavBar, interfaceContentLayout);
        return canvasStackWrapper;
    }

    // ------------------------------------------------------------------------
    // 2. PERFORMANCE MODULE
    // ------------------------------------------------------------------------
    private void initPerformanceScene() {
        HBox panelSplitLayout = new HBox(25);
        panelSplitLayout.setAlignment(Pos.TOP_LEFT);

        VBox formControlCard = new VBox(15);
        formControlCard.setStyle(CARD_STYLE);
        formControlCard.setPrefWidth(280);
        formControlCard.setPadding(new Insets(24));

        Label settingsHeader = new Label("Search Parameters");
        settingsHeader.setStyle(SECTION_TITLE);

        Label labelInputPrompt = new Label("Specify Exact Position Title:");
        labelInputPrompt.setStyle(LABEL_STYLE);

        TextField searchTextFieldInput = new TextField();
        searchTextFieldInput.setPromptText("Type matching role...");
        searchTextFieldInput.setStyle(INPUT_STYLE);
        TextFields.bindAutoCompletion(searchTextFieldInput, validJobTitles);

        Button btnExecuteQuery = new Button("Inspect Database Profile");
        btnExecuteQuery.setMaxWidth(Double.MAX_VALUE);
        bindButtonAnimations(btnExecuteQuery, PRIMARY_BTN, PRIMARY_BTN_HOVER);

        formControlCard.getChildren().addAll(settingsHeader, labelInputPrompt, searchTextFieldInput, btnExecuteQuery);

        VBox dynamicDataContentCard = new VBox(15);
        dynamicDataContentCard.setStyle(CARD_STYLE);
        HBox.setHgrow(dynamicDataContentCard, Priority.ALWAYS);
        dynamicDataContentCard.setPadding(new Insets(30));
        dynamicDataContentCard.setAlignment(Pos.CENTER);

        Label consoleOutputNode = new Label("Select a job from the list on the left to view metrics.");
        consoleOutputNode.setStyle(BODY_TEXT);
        consoleOutputNode.setWrapText(true);
        dynamicDataContentCard.getChildren().add(consoleOutputNode);

        btnExecuteQuery.setOnAction(e -> {
            String cleanQueryInput = searchTextFieldInput.getText().trim();
            if (!validJobTitles.contains(cleanQueryInput)) {
                dynamicDataContentCard.setStyle(CARD_STYLE + "-fx-border-color: #dfd2da; -fx-background-color: #fff5f5;");
                consoleOutputNode.setStyle(BODY_TEXT);
                consoleOutputNode.setText("❌ Input Unrecognized. Please use the suggestions.");
                return;
            }

            try (Connection conn = DatabaseConnector.getConnection()) {
                if (conn != null) {
                    try (Statement stmt = conn.createStatement()) {
                        String sql = "SELECT AVG(salary) AS avg_sal, AVG(experience_years) AS avg_exp, COUNT(*) AS total_count FROM my_table WHERE job_title = '" + cleanQueryInput + "'";
                        ResultSet rs = stmt.executeQuery(sql);
                        if (rs.next()) {
                            dynamicDataContentCard.setStyle(CARD_STYLE + "-fx-border-color: #dfd2da; -fx-background-color: #fff9f2;");

                            // ✨ APPLIED SCALED-UP VISIBILITY STYLING
                            consoleOutputNode.setStyle(OUTPUT_RESULT_TEXT);
                            consoleOutputNode.setText("🌿 PROFILE FOUND\n\nJob: " + cleanQueryInput + "\nAverage Salary: $" + String.format("%,.0f", rs.getDouble("avg_sal")) + "\nAverage Exp: " + String.format("%.1f", rs.getDouble("avg_exp")) + " yrs");
                        }
                    }
                }
            } catch (Exception ex) { consoleOutputNode.setText("❌ Error: " + ex.getMessage()); }
        });

        panelSplitLayout.getChildren().addAll(formControlCard, dynamicDataContentCard);
        performanceScene = new Scene(createBaseWorkspaceWrapper("Current Performance of a Job", panelSplitLayout), 850, 580);
    }

    // ------------------------------------------------------------------------
    // 3. COMPARISON MODULE
    // ------------------------------------------------------------------------
    private void initComparisonScene() {
        HBox panelSplitLayout = new HBox(25);
        panelSplitLayout.setAlignment(Pos.TOP_LEFT);

        VBox inputControlBlock = new VBox(15);
        inputControlBlock.setStyle(CARD_STYLE);
        inputControlBlock.setPrefWidth(280);
        inputControlBlock.setPadding(new Insets(24));

        Label parametersLabel = new Label("Select Comparison Elements");
        parametersLabel.setStyle(SECTION_TITLE);

        TextField entryField1 = new TextField();
        entryField1.setPromptText("First position...");
        entryField1.setStyle(INPUT_STYLE);
        TextField entryField2 = new TextField();
        entryField2.setPromptText("Second position...");
        entryField2.setStyle(INPUT_STYLE);

        TextFields.bindAutoCompletion(entryField1, validJobTitles);
        TextFields.bindAutoCompletion(entryField2, validJobTitles);

        Button btnDrawChart = new Button("Render Dynamic Comparison");
        btnDrawChart.setMaxWidth(Double.MAX_VALUE);
        bindButtonAnimations(btnDrawChart, PRIMARY_BTN, PRIMARY_BTN_HOVER);

        inputControlBlock.getChildren().addAll(parametersLabel, entryField1, entryField2, btnDrawChart);

        CategoryAxis xAxis = new CategoryAxis();
        xAxis.setLabel("Job Titles");

        NumberAxis yAxis = new NumberAxis(0, 250000, 50000);
        yAxis.setAutoRanging(false);
        yAxis.setLabel("Annual Income ($)");

        BarChart<String, Number> visualBarChart = new BarChart<>(xAxis, yAxis);
        visualBarChart.setTitle("Job Comparison Chart");
        visualBarChart.setLegendVisible(false);
        visualBarChart.setAnimated(false);
        HBox.setHgrow(visualBarChart, Priority.ALWAYS);

        btnDrawChart.setOnAction(e -> {
            String role1 = entryField1.getText().trim();
            String role2 = entryField2.getText().trim();

            if (!validJobTitles.contains(role1) || !validJobTitles.contains(role2)) {
                new Alert(Alert.AlertType.WARNING, "Please choose two valid jobs.").showAndWait();
                return;
            }

            visualBarChart.getData().clear();

            XYChart.Data<String, Number> dataNode1 = new XYChart.Data<>(role1, 0);
            XYChart.Data<String, Number> dataNode2 = new XYChart.Data<>(role2, 0);

            XYChart.Series<String, Number> series = new XYChart.Series<>();
            series.getData().addAll(dataNode1, dataNode2);
            visualBarChart.getData().add(series);

            try (Connection conn = DatabaseConnector.getConnection()) {
                if (conn != null) {
                    try (Statement stmt = conn.createStatement()) {
                        ResultSet rs1 = stmt.executeQuery("SELECT AVG(salary) as s FROM my_table WHERE job_title = '" + role1 + "'");
                        double sal1 = rs1.next() ? rs1.getDouble("s") : 0;

                        ResultSet rs2 = stmt.executeQuery("SELECT AVG(salary) as s FROM my_table WHERE job_title = '" + role2 + "'");
                        double sal2 = rs2.next() ? rs2.getDouble("s") : 0;

                        Timeline timeline = new Timeline();
                        timeline.getKeyFrames().addAll(
                                new KeyFrame(Duration.ZERO, new KeyValue(dataNode1.YValueProperty(), 0), new KeyValue(dataNode2.YValueProperty(), 0)),
                                new KeyFrame(Duration.millis(900), new KeyValue(dataNode1.YValueProperty(), sal1), new KeyValue(dataNode2.YValueProperty(), sal2))
                        );
                        timeline.play();
                    }
                }
            } catch (Exception ex) { ex.printStackTrace(); }
        });

        panelSplitLayout.getChildren().addAll(inputControlBlock, visualBarChart);
        VBox finalLayoutWrapper = createBaseWorkspaceWrapper("Comparison Between Two Jobs", panelSplitLayout);
        comparisonScene = new Scene(finalLayoutWrapper, 850, 580);
        comparisonScene.getStylesheets().add(CHART_STYLE_SHEET);
    }

    // ------------------------------------------------------------------------
    // 4. PREDICTION MODULE
    // ------------------------------------------------------------------------
    private void initPredictionScene() {
        HBox panelSplitLayout = new HBox(25);
        panelSplitLayout.setAlignment(Pos.TOP_LEFT);

        VBox constraintsCardBox = new VBox(15);
        constraintsCardBox.setStyle(CARD_STYLE);
        constraintsCardBox.setPrefWidth(280);
        constraintsCardBox.setPadding(new Insets(24));

        Label panelHeadingLabel = new Label("Predictive Adjustments");
        panelHeadingLabel.setStyle(SECTION_TITLE);

        Label labelTitleInput = new Label("Target Job Designation:");
        labelTitleInput.setStyle(LABEL_STYLE);
        TextField predictJobInput = new TextField();
        predictJobInput.setPromptText("Type role target...");
        predictJobInput.setStyle(INPUT_STYLE);
        TextFields.bindAutoCompletion(predictJobInput, validJobTitles);

        Label labelExpInput = new Label("Career Depth Index (Years):");
        labelExpInput.setStyle(LABEL_STYLE);
        TextField predictExpInput = new TextField();
        predictExpInput.setPromptText("E.g. 5, 10, 15");
        predictExpInput.setStyle(INPUT_STYLE);

        Button btnRunCalculations = new Button("Compute Horizon Projection");
        btnRunCalculations.setMaxWidth(Double.MAX_VALUE);
        bindButtonAnimations(btnRunCalculations, PRIMARY_BTN, PRIMARY_BTN_HOVER);

        constraintsCardBox.getChildren().addAll(panelHeadingLabel, labelTitleInput, predictJobInput, labelExpInput, predictExpInput, btnRunCalculations);

        VBox computationalConsoleLogCard = new VBox(15);
        computationalConsoleLogCard.setStyle(CARD_STYLE);
        HBox.setHgrow(computationalConsoleLogCard, Priority.ALWAYS);
        computationalConsoleLogCard.setPadding(new Insets(30));
        computationalConsoleLogCard.setAlignment(Pos.CENTER);

        Label calculationResultsNode = new Label("Supply parameters to review future trend projections.");
        calculationResultsNode.setStyle(BODY_TEXT);
        calculationResultsNode.setWrapText(true);
        computationalConsoleLogCard.getChildren().add(calculationResultsNode);

        btnRunCalculations.setOnAction(e -> {
            String role = predictJobInput.getText().trim();
            String expText = predictExpInput.getText().trim();

            if (!validJobTitles.contains(role)) {
                calculationResultsNode.setStyle(BODY_TEXT);
                calculationResultsNode.setText("❌ Unknown job title.");
                return;
            }

            try {
                double targetExp = Double.parseDouble(expText);
                try (Connection conn = DatabaseConnector.getConnection()) {
                    if (conn != null) {
                        try (Statement stmt = conn.createStatement()) {
                            ResultSet rs = stmt.executeQuery("SELECT AVG(salary) as avg_sal FROM my_table WHERE job_title = '" + role + "' AND experience_years BETWEEN " + (targetExp-3) + " AND " + (targetExp+3));
                            if (rs.next() && rs.getDouble("avg_sal") > 0) {
                                computationalConsoleLogCard.setStyle(CARD_STYLE + "-fx-border-color: #dfd2da; -fx-background-color: #fff9f2;");

                                // ✨ APPLIED SCALED-UP VISIBILITY STYLING
                                calculationResultsNode.setStyle(OUTPUT_RESULT_TEXT);
                                calculationResultsNode.setText("🔮 HORIZON MAP\n\nEstimated Salary: $" + String.format("%,.2f", rs.getDouble("avg_sal")));
                            } else {
                                calculationResultsNode.setStyle(BODY_TEXT);
                                calculationResultsNode.setText("🔮 TREND EXTRAPOLATION\nPredicting standard scaling for this profile...");
                            }
                        }
                    }
                }
            } catch (Exception ex) { calculationResultsNode.setText("❌ Input Error."); }
        });

        panelSplitLayout.getChildren().addAll(constraintsCardBox, computationalConsoleLogCard);
        predictionScene = new Scene(createBaseWorkspaceWrapper("Predict Future Performance!", panelSplitLayout), 850, 580);
    }

    public static void main(String[] args) {
        launch(args);
    }
}