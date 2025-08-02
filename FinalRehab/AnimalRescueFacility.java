package FinalRehab;

public class AnimalRescueFacility extends BuildingFacility {

    // this method is supposed to be an override of abstract class BuildingFacility, which doesn't appear in the AnimalApp
    // I think this may belong better as an interface that can be grabbed more easily by AnimalApp, because this class is not connected to any of the other classes in this project, except its parent abstract class BuildingFacility
    @Override
    public void displayBuildingFunction() {
        System.out.println("This is an animal rescue facility whose function is to treat injured animals and the goal is to release them again in the wild.");
    }

}
