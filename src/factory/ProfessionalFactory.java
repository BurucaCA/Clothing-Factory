package factory;

import products.Top;
import products.Pants;
import products.Shoes;
import products.professional.*;


//professional factory for all professional clothing; forces each piece of the outfit to match with one single style
public class ProfessionalFactory implements GarmentFactory {

    public Top createTop() {

        return new ProfessionalTop();
    }

    public Pants createPants() {

        return new ProfessionalPants();
    }

    public Shoes createShoes() {

        return new ProfessionalShoes();
    }
}