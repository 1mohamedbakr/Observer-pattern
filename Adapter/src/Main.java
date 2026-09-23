//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.

    Vehicle vehicle = new Car();
    printVehicle(vehicle);

    Vehicle bikeAdabter= new BikeAdabter();
    printVehicle(bikeAdabter);
}
public static void printVehicle(Vehicle vehicle){
    vehicle.push();
    vehicle.horn();
    vehicle.stop();
}
