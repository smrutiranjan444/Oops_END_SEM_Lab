// Vehicle Interface
interface Vehicle {

    void changeGear(int newGear);

    void speedUp(int increment);

    void applyBrakes(int decrement);
}

// Bike Class
class Bike implements Vehicle {

    int gear;
    int speed;

    // Constructor
    Bike(int gear, int speed) {
        this.gear = gear;
        this.speed = speed;
    }

    @Override
    public void changeGear(int newGear) {
        gear = newGear;
    }

    @Override
    public void speedUp(int increment) {
        speed += increment;
    }

    @Override
    public void applyBrakes(int decrement) {
        speed -= decrement;
    }

    public void display() {
        System.out.println("Bike -> Gear: " + gear + ", Speed: " + speed);
    }
}

// Bicycle Class
class Bicycle implements Vehicle {

    int gear;
    int speed;

    // Constructor
    Bicycle(int gear, int speed) {
        this.gear = gear;
        this.speed = speed;
    }

    @Override
    public void changeGear(int newGear) {
        gear = newGear;
    }

    @Override
    public void speedUp(int increment) {
        speed += increment;
    }

    @Override
    public void applyBrakes(int decrement) {
        speed -= decrement;
    }

    public void display() {
        System.out.println("Bicycle -> Gear: " + gear + ", Speed: " + speed);
    }
}

// Test Class (Main Class)
public class Q2 {

    public static void main(String[] args) {
        System.out.println();

        // Create Bike object
        Bike bike = new Bike(1, 20);
        bike.changeGear(3);
        bike.speedUp(30);
        bike.applyBrakes(10);
        bike.display();
        System.out.println();

        // Create Bicycle object
        Bicycle bicycle = new Bicycle(2, 10);
        bicycle.changeGear(4);
        bicycle.speedUp(15);
        bicycle.applyBrakes(5);
        bicycle.display();
        System.out.println();
    }
}