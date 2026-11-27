package dk.sea;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        //Test IceCreamTruck
        IceCreamTruck ict = new IceCreamTruck();
        ict.createAnIceCream("Lemon");  //The IceCream Truck own creates a Lemon Ice, so he/she is ready for a sale

        String[] iceCreamTypes = {"Fragola", "Mint"};
        IceCream bougthIce = ict.askForAnIceCreamWithIceCreamScopes(iceCreamTypes);   //A customer asks for an IceCream, with certain types of ice
                                                                                       //But we create a new ice insterad of using the one already made !!

        System.out.println("You bought: " + bougthIce.getTypesOfIceInThisIceCream());
    }
}
