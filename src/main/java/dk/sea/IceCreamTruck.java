package dk.sea;

public class IceCreamTruck {

    private IceCream ice = null;

    /**
     * WIth this method a ice cream with ONE initial flaour can be created
     * @param flavour
     */
    public void createAnIceCream(String flavour) {
        ice = new IceCream();
        ice.addIce(flavour);
    }

    /**
     * Order an ice cream with many different scopes of ice flavours
     * @param iceCreamTypes
     * @return
     */
    public IceCream askForAnIceCreamWithIceCreamScopes(String[] iceCreamTypes) {
        //IceCream iceCream = new IceCream();



        for(String iceTypes: iceCreamTypes) {
            this.ice.addIce(iceTypes);
        }
        return this.ice;
    }
}
