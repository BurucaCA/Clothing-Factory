import factory.*;

import products.Top;
import products.Pants;
import products.Shoes;

//For the purpose of showcasing the Abstract Factory, each piece of clothing will only have one method in it
//to describe the clothing since per the assignment, the handout doesn't exactly tell us to name each clothing or make it print out
//what the image is showing



public class DriverClass {
    public static void main(String[] args) {

        //  Test 1: Professional outfit
        System.out.println("Style: PROFESSIONAL:");

        GarmentFactory professionalFactory = new ProfessionalFactory();
        professionalFactory.createPants().describeWear();
        professionalFactory.createShoes().describeWear();
        professionalFactory.createTop().describeWear();


        //  Test 2: Casual outfit
        System.out.println("\nStyle: CASUAL");

        GarmentFactory casualFactory = new  CasualFactory();

        casualFactory.createPants().describeWear();
        casualFactory.createShoes().describeWear();
        casualFactory.createTop().describeWear();

        //  Test 3: Party outfit
        System.out.println("\nStyle: PARTY");

        GarmentFactory partyFactory = new PartyFactory();
        partyFactory.createPants().describeWear();
        partyFactory.createShoes().describeWear();
        partyFactory.createTop().describeWear();
    }
}