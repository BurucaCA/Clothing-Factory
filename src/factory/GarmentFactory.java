package factory;

import products.Top;
import products.Pants;
import products.Shoes;


//GarmentFactory allows for new factories to form and doesn't limit the styles to strictly be casual or party or professional
public interface GarmentFactory {
    Top createTop();
    Pants createPants();
    Shoes createShoes();
}
