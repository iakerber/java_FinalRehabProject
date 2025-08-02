package FinalRehab;

import javafx.beans.property.SimpleStringProperty;

// Animal class inherits from Organism

public class Animal extends Organism {

    // list of properties for Animal class
    private final SimpleStringProperty species;
    private final SimpleStringProperty name;
    private final SimpleStringProperty medicalCondition;
    private final SimpleStringProperty weight;
    private final SimpleStringProperty diet;
    private final SimpleStringProperty feedTimes;
    private final SimpleStringProperty dehydrateSeverity;
    private final SimpleStringProperty brokenBones;
    private final SimpleStringProperty bedding;


    // constructor with all parameters
    public Animal(String species, String name, String medicalCondition, String weight, String diet, String feedTimes, String dehydrateSeverity, String brokenBones, String bedding) {
        this.species = new SimpleStringProperty(species);
        this.name = new SimpleStringProperty(name);
        this.medicalCondition = new SimpleStringProperty(medicalCondition);
        this.weight = new SimpleStringProperty(weight);
        this.diet = new SimpleStringProperty(diet);
        this.feedTimes = new SimpleStringProperty(feedTimes);
        this.dehydrateSeverity = new SimpleStringProperty(dehydrateSeverity);
        this.brokenBones = new SimpleStringProperty(brokenBones);
        this.bedding = new SimpleStringProperty(bedding);
    }

    // getters and setters for all attributes
    public String getSpecies() {
        return species.get();
    }

    public void setSpecies(String species) {
        this.species.set(species);
    }

    public String getName() {
        return name.get();
    }

    public void setName(String name) {
        this.name.set(name);
    }

    public String getMedicalCondition() {
        return medicalCondition.get();
    }

    public void setMedicalCondition(String medicalCondition) {
        this.medicalCondition.set(medicalCondition);
    }

    public String getWeight() {
        return weight.get();
    }

    public void setWeight(String weight) {
        this.weight.set(weight);
    }

    public String getDiet() {
        return diet.get();
    }

    public void setDiet(String diet) {
        this.diet.set(diet);
    }

    public String getFeedTimes() {
        return feedTimes.get();
    }

    public void setFeedTimes(String feedTimes) {
        this.feedTimes.set(feedTimes);
    }

    public String getDehydrateSeverity() {
        return dehydrateSeverity.get();
    }

    public void setDehydrateSeverity(String dehydrateSeverity) {
        this.dehydrateSeverity.set(dehydrateSeverity);
    }

    public String getBrokenBones() {
        return brokenBones.get();
    }

    public void setBrokenBones(String brokenBones) {
        this.brokenBones.set(brokenBones);
    }

    public String getBedding() {
        return bedding.get();
    }

    public void setBedding(String bedding) {
        this.bedding.set(bedding);
    }

    // method addAnimal to add animal to list of animals during intake - prints out to console
    public void addAnimal(Animal newAnimal) {
        System.out.println("Animal " + newAnimal.getName() +  " added to animals in facility."); 
    }

    // override of abstract method from abstract class Organism
    @Override
    public String display(){
        return ("These are all injured animals brought to facility for treatment and hopefully eventual release into the wild.");
    }

}
