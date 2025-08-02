package FinalRehab;

import javafx.beans.property.SimpleStringProperty;
//added
import javafx.beans.property.StringProperty;

// Rabbit class inherits from Animal
public class Rabbit extends Animal {
    //public SimpleStringProperty furColor;
    // added
    private StringProperty furColor = new SimpleStringProperty();

    // class to convert furColor to property for easier use in configuring table and fetching furColor in AnimalApp
    public StringProperty furColorProperty() {
        return furColor;
    }

    // constructor with all parameters for Rabbit
    public Rabbit(String name, String medicalCondition, String weight, String diet, String feedTimes, String dehydrateSeverity, String brokenBones, String bedding, String furColor) {
        super("Rabbit", name, medicalCondition, weight, diet, feedTimes, dehydrateSeverity, brokenBones, bedding); // Set the species in the superclass constructor
        this.furColor = new SimpleStringProperty(furColor);
    }

    // getter and setter for fur color
    public final String getFurColor() {
        return furColorProperty().get();
    }


    public void setFurColor(String furColor) {
        furColorProperty().set(furColor);
        
    }

    // method addAnimal to include subClass Rabbit
    public void addRabbit(Rabbit newRabbit) {
        System.out.println("Animal " + newRabbit.getName() +  " added to animals in facility."); 
    }

}
