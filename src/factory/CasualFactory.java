package factory;

import products.Top;
import products.Pants;
import products.Shoes;
import products.casual.*;

//Casual factory for all casual clothing; forces each piece of the outfit to match with one single style
public class CasualFactory implements GarmentFactory {
    public Top createTop() {

            return new CasualTop();
    }

    public Pants createPants() {

            return new CasualPants();
    }

    public Shoes createShoes() {

            return new CasualShoes();
    }

}
