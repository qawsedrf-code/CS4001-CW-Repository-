import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import java.util.ArrayList;

public class GadgetShop extends Application {

    private final TextField modelField = new TextField();
    private final TextField priceField = new TextField();
    private final TextField weightField = new TextField();
    private final TextField widthField = new TextField();
    private final TextField heightField = new TextField();
    private final TextField depthField = new TextField();
    private final TextField creditField = new TextField();
    private final TextField memoryField = new TextField();
    private final TextField phoneNumberField = new TextField();
    private final TextField durationField = new TextField();
    private final TextField downloadField = new TextField();
    private final TextField displayNumberField = new TextField();
    private final TextArea logArea = new TextArea();
    private final Label countLabel = new Label("Gadgets in shop: 0");
    private final ArrayList<Gadget> gadgets = new ArrayList<>();

    @Override
    public void start(Stage stage) {
        Pane root = new Pane();

        // --- Title ---
        Label titleLabel = new Label("Gadget Shop Manager");
        titleLabel.setLayoutX(20); titleLabel.setLayoutY(10);
        titleLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        // --- Model ---
        Label modelLabel = new Label("Model:");
        modelLabel.setLayoutX(20); modelLabel.setLayoutY(50);
        modelField.setLayoutX(160); modelField.setLayoutY(47);
        modelField.setPrefWidth(200);
        modelField.setPromptText("e.g. iPhone 15");

        // --- Price ---
        Label priceLabel = new Label("Price:");
        priceLabel.setLayoutX(20); priceLabel.setLayoutY(80);
        Label pricePrefixLabel = new Label("£");
        pricePrefixLabel.setLayoutX(160); pricePrefixLabel.setLayoutY(80);
        priceField.setLayoutX(175); priceField.setLayoutY(77);
        priceField.setPrefWidth(120);
        priceField.setPromptText("0.00");

        // --- Weight ---
        Label weightLabel = new Label("Weight:");
        weightLabel.setLayoutX(20); weightLabel.setLayoutY(110);
        weightField.setLayoutX(160); weightField.setLayoutY(107);
        weightField.setPrefWidth(100);
        weightField.setPromptText("0");
        Label weightSuffix = new Label("g");
        weightSuffix.setLayoutX(265); weightSuffix.setLayoutY(110);

        // --- Size ---
        Label sizeLabel = new Label("Size (W x H x D):");
        sizeLabel.setLayoutX(20); sizeLabel.setLayoutY(140);
        widthField.setLayoutX(160); widthField.setLayoutY(137);
        widthField.setPrefWidth(55); widthField.setPromptText("W");
        Label x1 = new Label("x");
        x1.setLayoutX(220); x1.setLayoutY(140);
        heightField.setLayoutX(232); heightField.setLayoutY(137);
        heightField.setPrefWidth(55); heightField.setPromptText("H");
        Label x2 = new Label("x");
        x2.setLayoutX(292); x2.setLayoutY(140);
        depthField.setLayoutX(304); depthField.setLayoutY(137);
        depthField.setPrefWidth(55); depthField.setPromptText("D");
        Label sizeSuffix = new Label("mm");
        sizeSuffix.setLayoutX(364); sizeSuffix.setLayoutY(140);

        // --- Credit ---
        Label creditLabel = new Label("Credit (Mobile only):");
        creditLabel.setLayoutX(20); creditLabel.setLayoutY(170);
        creditField.setLayoutX(160); creditField.setLayoutY(167);
        creditField.setPrefWidth(100);
        creditField.setPromptText("0");
        Label creditSuffix = new Label("mins");
        creditSuffix.setLayoutX(265); creditSuffix.setLayoutY(170);

        // --- Memory ---
        Label memoryLabel = new Label("Memory (MP3 only):");
        memoryLabel.setLayoutX(20); memoryLabel.setLayoutY(200);
        memoryField.setLayoutX(160); memoryField.setLayoutY(197);
        memoryField.setPrefWidth(100);
        memoryField.setPromptText("0");
        Label memorySuffix = new Label("MB");
        memorySuffix.setLayoutX(265); memorySuffix.setLayoutY(200);

        // --- Divider ---
        Label divider1 = new Label("------- Call / Download -------");
        divider1.setLayoutX(20); divider1.setLayoutY(228);
        divider1.setStyle("-fx-text-fill: grey; -fx-font-size: 11px;");

        // --- Phone Number ---
        Label phoneNumberLabel = new Label("Phone Number:");
        phoneNumberLabel.setLayoutX(20); phoneNumberLabel.setLayoutY(255);
        Label phonePrefixLabel = new Label("+44");
        phonePrefixLabel.setLayoutX(160); phonePrefixLabel.setLayoutY(255);
        phonePrefixLabel.setStyle("-fx-font-weight: bold;");
        phoneNumberField.setLayoutX(190); phoneNumberField.setLayoutY(252);
        phoneNumberField.setPrefWidth(130);
        phoneNumberField.setPromptText("7700 000000");

        // --- Duration ---
        Label durationLabel = new Label("Duration:");
        durationLabel.setLayoutX(20); durationLabel.setLayoutY(285);
        durationField.setLayoutX(160); durationField.setLayoutY(282);
        durationField.setPrefWidth(100);
        durationField.setPromptText("0");
        Label durationSuffix = new Label("mins");
        durationSuffix.setLayoutX(265); durationSuffix.setLayoutY(285);

        // --- Download Size ---
        Label downloadLabel = new Label("Download Size:");
        downloadLabel.setLayoutX(20); downloadLabel.setLayoutY(315);
        downloadField.setLayoutX(160); downloadField.setLayoutY(312);
        downloadField.setPrefWidth(100);
        downloadField.setPromptText("0");
        Label downloadSuffix = new Label("MB");
        downloadSuffix.setLayoutX(265); downloadSuffix.setLayoutY(315);

        // --- Display Number ---
        Label displayNumberLabel = new Label("Display Number:");
        displayNumberLabel.setLayoutX(20); displayNumberLabel.setLayoutY(345);
        displayNumberField.setLayoutX(160); displayNumberField.setLayoutY(342);
        displayNumberField.setPrefWidth(100);
        displayNumberField.setPromptText("Index in list");

        // --- Divider ---
        Label divider2 = new Label("------- Actions -------");
        divider2.setLayoutX(20); divider2.setLayoutY(373);
        divider2.setStyle("-fx-text-fill: grey; -fx-font-size: 11px;");

        // --- Buttons Row 1 ---
        Button addMobileButton = new Button("Add Mobile");
        addMobileButton.setLayoutX(20); addMobileButton.setLayoutY(395);
        addMobileButton.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");

        Button addMP3Button = new Button("Add MP3");
        addMP3Button.setLayoutX(115); addMP3Button.setLayoutY(395);
        addMP3Button.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white;");

        Button clearButton = new Button("Clear");
        clearButton.setLayoutX(200); clearButton.setLayoutY(395);

        Button displayAllButton = new Button("Display All");
        displayAllButton.setLayoutX(265); displayAllButton.setLayoutY(395);

        Button deleteGadgetButton = new Button("Delete Gadget");
        deleteGadgetButton.setLayoutX(360); deleteGadgetButton.setLayoutY(395);
        deleteGadgetButton.setStyle("-fx-background-color: #f44336; -fx-text-fill: white;");

        // --- Buttons Row 2 ---
        Button makeCallButton = new Button("Make A Call");
        makeCallButton.setLayoutX(20); makeCallButton.setLayoutY(430);

        Button downloadMusicButton = new Button("Download Music");
        downloadMusicButton.setLayoutX(120); downloadMusicButton.setLayoutY(430);

        Button addCreditButton = new Button("Add Credit");
        addCreditButton.setLayoutX(255); addCreditButton.setLayoutY(430);

        Button deleteMusicButton = new Button("Delete Music");
        deleteMusicButton.setLayoutX(345); deleteMusicButton.setLayoutY(430);

        // --- Count Label ---
        countLabel.setLayoutX(20); countLabel.setLayoutY(465);
        countLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: green;");

        // --- Log Area ---
        logArea.setLayoutX(20);
        logArea.setLayoutY(490);
        logArea.setPrefWidth(540);
        logArea.setPrefHeight(150);
        logArea.setEditable(false);
        logArea.setPromptText("Output will appear here...");

        // --- Button Actions ---

        addMobileButton.setOnAction(e -> {
            try {
                String model = modelField.getText().trim();
                double price = Double.parseDouble(priceField.getText().trim());
                int weight = Integer.parseInt(weightField.getText().trim());
                String size = widthField.getText().trim() + "mm x "
                        + heightField.getText().trim() + "mm x "
                        + depthField.getText().trim() + "mm";
                int credit = Integer.parseInt(creditField.getText().trim());
                Mobile m = new Mobile(model, price, weight, size, credit);
                gadgets.add(m);
                logArea.appendText("? Added Mobile: " + model + " | £" + price
                        + " | " + weight + "g | " + size
                        + " | " + credit + " mins credit"
                        + System.lineSeparator());
                updateCount();
            } catch (NumberFormatException ex) {
                showError("Invalid input. Please check Price, Weight and Credit are numbers.");
            }
        });

        addMP3Button.setOnAction(e -> {
            try {
                String model = modelField.getText().trim();
                double price = Double.parseDouble(priceField.getText().trim());
                int weight = Integer.parseInt(weightField.getText().trim());
                String size = widthField.getText().trim() + "mm x "
                        + heightField.getText().trim() + "mm x "
                        + depthField.getText().trim() + "mm";
                int memory = Integer.parseInt(memoryField.getText().trim());
                MP3 mp3 = new MP3(model, price, weight, size, memory);
                gadgets.add(mp3);
                logArea.appendText("? Added MP3: " + model + " | £" + price
                        + " | " + weight + "g | " + size
                        + " | " + memory + "MB memory"
                        + System.lineSeparator());
                updateCount();
            } catch (NumberFormatException ex) {
                showError("Invalid input. Please check Price, Weight and Memory are numbers.");
            }
        });

        clearButton.setOnAction(e -> {
            modelField.clear();
            priceField.clear();
            weightField.clear();
            widthField.clear();
            heightField.clear();
            depthField.clear();
            creditField.clear();
            memoryField.clear();
            phoneNumberField.clear();
            durationField.clear();
            downloadField.clear();
            displayNumberField.clear();
            logArea.appendText("--- Fields cleared ---" + System.lineSeparator());
        });

        displayAllButton.setOnAction(e -> {
            if (gadgets.isEmpty()) {
                logArea.appendText("No gadgets in the list yet." + System.lineSeparator());
            } else {
                logArea.appendText("--- Displaying all gadgets ---" + System.lineSeparator());
                for (int i = 0; i < gadgets.size(); i++) {
                    logArea.appendText("--- Gadget [" + i + "] ---" + System.lineSeparator());
                    if (gadgets.get(i) instanceof Mobile) {
                        Mobile m = (Mobile) gadgets.get(i);
                        logArea.appendText("Type: Mobile" + System.lineSeparator());
                        logArea.appendText("Model: " + m.getName() + System.lineSeparator());
                        logArea.appendText("Price: £" + m.getPrice() + System.lineSeparator());
                        logArea.appendText("Weight: " + m.getWeight() + "g" + System.lineSeparator());
                        logArea.appendText("Size: " + m.getSize() + System.lineSeparator());
                        logArea.appendText("Credit: " + m.getCredit() + " mins" + System.lineSeparator());
                    } else if (gadgets.get(i) instanceof MP3) {
                        MP3 mp3 = (MP3) gadgets.get(i);
                        logArea.appendText("Type: MP3" + System.lineSeparator());
                        logArea.appendText("Model: " + mp3.getName() + System.lineSeparator());
                        logArea.appendText("Price: £" + mp3.getPrice() + System.lineSeparator());
                        logArea.appendText("Weight: " + mp3.getWeight() + "g" + System.lineSeparator());
                        logArea.appendText("Size: " + mp3.getSize() + System.lineSeparator());
                        logArea.appendText("Memory: " + mp3.getMemory() + "MB" + System.lineSeparator());
                    }
                }
            }
        });

        makeCallButton.setOnAction(e -> {
            int index = getDisplayNumber();
            if (index != -1) {
                try {
                    Mobile m = (Mobile) gadgets.get(index);
                    String phoneNumber = "+44" + phoneNumberField.getText().trim();
                    int duration = Integer.parseInt(durationField.getText().trim());
                    m.makeCall(phoneNumber, duration);
                    logArea.appendText("? Call attempted on gadget [" + index + "] to "
                            + phoneNumber + System.lineSeparator());
                } catch (ClassCastException ex) {
                    showError("Gadget at index " + index + " is not a Mobile phone.");
                } catch (NumberFormatException ex) {
                    showError("Duration must be a whole number.");
                }
            }
        });

        downloadMusicButton.setOnAction(e -> {
            int index = getDisplayNumber();
            if (index != -1) {
                try {
                    MP3 mp3 = (MP3) gadgets.get(index);
                    int downloadSize = Integer.parseInt(downloadField.getText().trim());
                    mp3.downloadMusic(downloadSize);
                    logArea.appendText("? Download attempted on gadget [" + index + "]"
                            + System.lineSeparator());
                } catch (ClassCastException ex) {
                    showError("Gadget at index " + index + " is not an MP3 player.");
                } catch (NumberFormatException ex) {
                    showError("Download size must be a whole number.");
                }
            }
        });

        deleteGadgetButton.setOnAction(e -> {
            int index = getDisplayNumber();
            if (index != -1) {
                String name = gadgets.get(index).getName();
                gadgets.remove(index);
                logArea.appendText("? Deleted gadget [" + index + "]: "
                        + name + System.lineSeparator());
                updateCount();
            }
        });

        addCreditButton.setOnAction(e -> {
            int index = getDisplayNumber();
            if (index != -1) {
                try {
                    if (gadgets.get(index) instanceof Mobile) {
                        Mobile m = (Mobile) gadgets.get(index);
                        int amount = Integer.parseInt(creditField.getText().trim());
                        m.addCredit(amount);
                        logArea.appendText("? Added " + amount + " mins credit to gadget ["
                                + index + "]" + System.lineSeparator());
                    } else {
                        showError("Gadget at index " + index + " is not a Mobile.");
                    }
                } catch (NumberFormatException ex) {
                    showError("Credit amount must be a whole number.");
                }
            }
        });

        deleteMusicButton.setOnAction(e -> {
            int index = getDisplayNumber();
            if (index != -1) {
                try {
                    if (gadgets.get(index) instanceof MP3) {
                        MP3 mp3 = (MP3) gadgets.get(index);
                        int size = Integer.parseInt(downloadField.getText().trim());
                        mp3.deleteMusic(size);
                        logArea.appendText("? Deleted " + size + "MB of music from gadget ["
                                + index + "]" + System.lineSeparator());
                    } else {
                        showError("Gadget at index " + index + " is not an MP3 player.");
                    }
                } catch (NumberFormatException ex) {
                    showError("Size must be a whole number.");
                }
            }
        });

        // --- Add everything to root ---
        root.getChildren().addAll(
                titleLabel,
                modelLabel, modelField,
                priceLabel, pricePrefixLabel, priceField,
                weightLabel, weightField, weightSuffix,
                sizeLabel, widthField, x1, heightField, x2, depthField, sizeSuffix,
                creditLabel, creditField, creditSuffix,
                memoryLabel, memoryField, memorySuffix,
                divider1,
                phoneNumberLabel, phonePrefixLabel, phoneNumberField,
                durationLabel, durationField, durationSuffix,
                downloadLabel, downloadField, downloadSuffix,
                displayNumberLabel, displayNumberField,
                divider2,
                addMobileButton, addMP3Button, clearButton,
                displayAllButton, deleteGadgetButton,
                makeCallButton, downloadMusicButton,
                addCreditButton, deleteMusicButton,
                countLabel,
                logArea
        );

        stage.setScene(new Scene(root, 600, 660));
        stage.setTitle("Gadget Shop");
        stage.show();
    }

    private void updateCount() {
        countLabel.setText("Gadgets in shop: " + gadgets.size());
    }

    private int getDisplayNumber() {
        int displayNumber = -1;
        try {
            int input = Integer.parseInt(displayNumberField.getText().trim());
            if (input >= 0 && input < gadgets.size()) {
                displayNumber = input;
            } else {
                showError("Number out of range. Please enter a number between 0 and "
                        + (gadgets.size() - 1) + ".");
            }
        } catch (NumberFormatException e) {
            showError("Display number must be a whole number (e.g. 0, 1, 2...).");
        }
        return displayNumber;
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Input Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.show();
    }

    public static void main(String[] args) { launch(); }
}