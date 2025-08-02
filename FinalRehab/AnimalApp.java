package FinalRehab;

// GUI for rehab facility intaking animals, using Animal Class and Rabbit Class

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.beans.property.SimpleStringProperty;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

// Array list created of new animals inputted and eventual output to txt file
import java.util.ArrayList;
import java.util.List;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Collections;

public class AnimalApp extends Application {

    // create a table for inputting each animal
    private TableView<Animal> tableView = new TableView<>();
    private final ObservableList<Animal> data = FXCollections.observableArrayList();

    // Label to display messages or results - message is located at bottom of table
    private Label messageLabel;
    private Label generalMessageLabel;

    // Array list of all animals inputted to send to eventual txt file
    List<String>animalList = new ArrayList<>();

    // Main class
    public static void main(String[] args) {
        // Launch the JavaFX application.
        launch(args); 
    }

    @Override
    public void start(Stage stage) {

        // Set the title of the window.
        stage.setTitle("Animal Intake Application"); 

        // Initialize TableView and set its items.
        tableView = new TableView<>();
        ObservableList<Animal> animals = FXCollections.observableArrayList(); // Allows automatic updates to the table.
        tableView.setItems(animals); 

        // setting up the scene in table view, creating column in table for each field
        TableColumn<Animal, String> speciesCol = new TableColumn<>("Species");
        speciesCol.setCellValueFactory(new PropertyValueFactory<>("species"));

        TableColumn<Animal, String> nameCol = new TableColumn<>("Name");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));

        TableColumn<Animal, String> medicalConditionCol = new TableColumn<>("Medical Condition");
        medicalConditionCol.setCellValueFactory(new PropertyValueFactory<>("medicalCondition"));

        TableColumn<Animal, String> weightCol = new TableColumn<>("Weight");
        weightCol.setCellValueFactory(new PropertyValueFactory<>("weight"));

        TableColumn<Animal, String> dietCol = new TableColumn<>("Diet");
        dietCol.setCellValueFactory(new PropertyValueFactory<>("diet"));

        TableColumn<Animal, String> feedTimesCol = new TableColumn<>("Feed Times");
        feedTimesCol.setCellValueFactory(new PropertyValueFactory<>("feedTimes"));

        TableColumn<Animal, String> dehydrateSeverityCol = new TableColumn<>("Dehydrate Severity");
        dehydrateSeverityCol.setCellValueFactory(new PropertyValueFactory<>("dehydrateSeverity"));

        TableColumn<Animal, String> brokenBonesCol = new TableColumn<>("Broken Bones");
        brokenBonesCol.setCellValueFactory(new PropertyValueFactory<>("brokenBones"));

        TableColumn<Animal, String> beddingCol = new TableColumn<>("Bedding");
        beddingCol.setCellValueFactory(new PropertyValueFactory<>("bedding"));

        // for recording furColor for subClass Rabbit
        TableColumn<Animal, String> furColorCol = new TableColumn<>("Fur Color");
       
        furColorCol.setCellValueFactory(cellData -> {
            Animal animal = cellData.getValue();
            if (animal instanceof Rabbit) {
                // return new SimpleStringProperty
                return ((Rabbit) animal).furColorProperty(); // get furColor input
            } else {
                return new SimpleStringProperty(""); // for non-Rabbits
            }
        });

        // add all columns into a table
        tableView.getColumns().add(speciesCol);
        tableView.getColumns().add(nameCol);
        tableView.getColumns().add(medicalConditionCol);
        tableView.getColumns().add(weightCol);
        tableView.getColumns().add(dietCol);
        tableView.getColumns().add(feedTimesCol);
        tableView.getColumns().add(dehydrateSeverityCol);
        tableView.getColumns().add(brokenBonesCol);
        tableView.getColumns().add(beddingCol);
        tableView.getColumns().add(furColorCol);

        tableView.setItems(data);



        // text fields for each field
        final TextField addSpecies = new TextField();
        addSpecies.setPromptText("Species");

        final TextField addName = new TextField();
        addName.setPromptText("Name");

        final TextField addMedicalCondition = new TextField();
        addMedicalCondition.setPromptText("Medical Condition");

        final TextField addWeight = new TextField();
        addWeight.setPromptText("Weight");

        final TextField addDiet = new TextField();
        addDiet.setPromptText("Diet");

        final TextField addFeedTimes = new TextField();
        addFeedTimes.setPromptText("Feed Times");

        final TextField addDehydrateSeverity = new TextField();
        addDehydrateSeverity.setPromptText("Dehydrate Severity");

        final TextField addBrokenBones = new TextField();
        addBrokenBones.setPromptText("Broken Bones");

        final TextField addBedding = new TextField();
        addBedding.setPromptText("Bedding");

        final TextField addFurColor = new TextField();
        addFurColor.setPromptText("Fur Color");

        // label for messages
        messageLabel = new Label("Ready to add animals!"); // Initial message.
        
        // label message that should have come from override display() method in Animal class fron abstract Organism class, but I couldn't figure that out
        generalMessageLabel = new Label("These are all injured animals brought to facility for treatment and hopefully eventual release into the wild.");
       

        // Create a button to add new animals (non-rabbits)
        Button addButton = new Button("Add Animal");

        // Create a button to add rabbit from subclass Rabbit, inherited from Animal class
        Button addRabbitButton = new Button("Add Rabbit");

        // Create a button to save inputted animals to txt file
        Button saveButton = new Button("Save to Txt File");

        // Define what happens when the add new animals button is clicked.
        addButton.setOnAction(e -> {
            try {
                // Get input from the fields.
                String species = addSpecies.getText();
                String name = addName.getText(); 
                String medicalCondition = addMedicalCondition.getText();
                String weight = addWeight.getText();
                String diet = addDiet.getText();
                String feedTimes = addFeedTimes.getText();
                String dehydrateSeverity = addDehydrateSeverity.getText();
                String brokenBones = addBrokenBones.getText();
                String bedding = addBedding.getText();

                // Validate input: ensure the two main fields are not empty.
                if (name.isEmpty() || species.isEmpty()) { 
                    throw new IllegalArgumentException("Name or Species cannot be empty.");
                }

                // Create a new Animal object and add it to the list.
                Animal newAnimal = new Animal(species, name, medicalCondition, weight, diet, feedTimes, dehydrateSeverity, brokenBones, bedding); 
                data.add(newAnimal);
                newAnimal.addAnimal(newAnimal); // Call the addAnimal method of the Animal class, which also adds message to console of successful addition.

                // Clear input fields and update the message label.
                addSpecies.clear();
                addName.clear();
                addMedicalCondition.clear();
                addWeight.clear();
                addDiet.clear();
                addFeedTimes.clear();
                addDehydrateSeverity.clear();
                addBrokenBones.clear();
                addBedding.clear();
                addFurColor.clear();

                // sets successful message at bottom of table
                messageLabel.setText("Animal " + name + " added!");

                // string to add to array in preparation for output to txt file
                String newAnimalString = ("Species: " + species + ", Name: " + name + ", Medical Condition: " + medicalCondition + ", Weight: " + weight + ", Diet: " + diet + ", Feed Times: " + feedTimes + ", Severity of dehydration: " + dehydrateSeverity + ", Broken Bones? " + brokenBones + ", Type of Bedding: " + bedding + ".");
                animalList.add(newAnimalString);

                // sort list alphabetically
                Collections.sort(animalList);

                // print to console the added animal
                for(String item:animalList) {
                    System.out.println(item);
                }

            } catch (IllegalArgumentException ex) {
                // Display error messages.
                messageLabel.setText("Error: " + ex.getMessage()); 
            }
        });

        // Button for adding Rabbit from Rabbit subclass, allowing addition of specific fur color
        
        addRabbitButton.setOnAction(e -> {
            Rabbit newRabbit = new Rabbit(addName.getText(), addMedicalCondition.getText(), addWeight.getText(), addDiet.getText(), addFeedTimes.getText(), addDehydrateSeverity.getText(), addBrokenBones.getText(), addBedding.getText(), addFurColor.getText());
            data.add(newRabbit);
            newRabbit.addRabbit(newRabbit);

                String species = addSpecies.getText();
                String name = addName.getText(); 
                String medicalCondition = addMedicalCondition.getText();
                String weight = addWeight.getText();
                String diet = addDiet.getText();
                String feedTimes = addFeedTimes.getText();
                String dehydrateSeverity = addDehydrateSeverity.getText();
                String brokenBones = addBrokenBones.getText();
                String bedding = addBedding.getText();
                String furColor = addFurColor.getText();
        
            
            // Clear input fields and update the message label.
            addSpecies.clear();
            addName.clear();
            addMedicalCondition.clear();
            addWeight.clear();
            addDiet.clear();
            addFeedTimes.clear();
            addDehydrateSeverity.clear();
            addBrokenBones.clear();
            addBedding.clear();
            addFurColor.clear();

            // successful addition of rabbit at bottom of table
            messageLabel.setText("Animal " + name + " added!");

            // string for array for output to txt file
            String newAnimalString = ("Species: " + "Rabbit" + ", Name: " + name + ", Medical Condition: " + medicalCondition + ", Weight: " + weight + ", Diet: " + diet + ", Feed Times: " + feedTimes + ", Severity of dehydration: " + dehydrateSeverity + ", Broken Bones? " + brokenBones + ", Type of Bedding: " + bedding + ", Fur Color: " + furColor + ".");
            animalList.add(newAnimalString);

            // sort animalList alphabetically
            Collections.sort(animalList);

            // print to console the added animal
            for(String item:animalList) {
                System.out.println(item);
            }
        });

        // save button logic writing of array of inputted animals to txt file named 'animalListOutput.txt'
        saveButton.setOnAction(event -> {
            String fileName = "animalListOutput.txt"; // file name

            // this will append to the txt file, or create a new txt file with this name and append to it
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, true))) {
                for (String line : animalList) {
                    writer.append(line);
                    writer.newLine(); // adding a new line after each string
                }

                // message of successful output to txt file written at bottom of table
                messageLabel.setText("Added animals successfully written to " + fileName);
            
            } catch (IOException e) {
                System.err.println("Error writing to file: " + e.getMessage());
            }
        });

        

         // Arrange input fields and the button in a horizontal box, divided into three rows.
        HBox hBox1 = new HBox(10); 
        hBox1.setPadding(new Insets(10, 10, 10, 10)); // Add padding.
        hBox1.getChildren().addAll(addSpecies, addName, addMedicalCondition, addWeight, addDiet); 

        HBox hBox2 = new HBox(10); 
        hBox2.setPadding(new Insets(10, 10, 10, 10)); // Add padding.
        hBox2.getChildren().addAll(addFeedTimes, addDehydrateSeverity, addBrokenBones, addBedding, addFurColor); 

        HBox hBox3 = new HBox(10); 
        hBox3.setPadding(new Insets(10, 10, 10, 10)); // Add padding.
        hBox3.getChildren().addAll(addButton, addRabbitButton, saveButton);

        // Arrange the table, input fields, buttons, and label in a vertical box.
        VBox vBox = new VBox(10);
        vBox.setPadding(new Insets(10, 10, 10, 10));
        vBox.getChildren().addAll(tableView, hBox1, hBox2, hBox3, messageLabel, generalMessageLabel);


        // Create the scene and set it on the stage.
        Scene scene = new Scene(vBox); 
        stage.setScene(scene);
        stage.show();


    }



}
