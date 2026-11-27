package dk.sea;

import java.util.ArrayList;

public class IceCream {

    private ArrayList<String> typesOfIceInThisIceCream = new ArrayList<>();

    /**
     * Used to add ice scopes to a ice cream
     * This icecream can contain endless amount of ice scopes
     * @param scopeOfIce
     */
    public void addIce(String scopeOfIce) {
        typesOfIceInThisIceCream.add(scopeOfIce);
    }


    public ArrayList<String> getTypesOfIceInThisIceCream() {
        return typesOfIceInThisIceCream;
    }
}
