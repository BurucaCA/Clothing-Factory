package factory;

import products.Top;
import products.Pants;
import products.Shoes;
import products.party.*;

//Party factory for all party clothing; forces each piece of the outfit to match with one single style
public class PartyFactory implements GarmentFactory {
    public Top createTop() {
        return new PartyTop();
    }

    public Pants createPants() {
        return new PartyPants();
    }

    public Shoes createShoes() {
        return new PartyShoes();
    }

}

