class vehicle{
    int speed;
    String color;
    String fuelType;

    public void displayDetails(){}

}

class car extends vehicle{
    int numDoors=4;
    
    public void displayDetails(){
        System.out.println(numDoors+speed+color+fuelType);
    }
}

class bike extends vehicle{
    int hasGear;

    public void displayDetails(){
        System.out.println(hasGear+speed+color+fuelType);
    }
}

public class gptq2 {
    public static void main(String[] args){
        car newcar = new car();
        newcar.speed = 120;
        newcar.color = "blue";
        newcar.fuelType = "diesel";

        bike newbike = new bike();
        newbike.color = "black";
        newbike.fuelType = "petrol";
        newbike.speed = 200;
        newbike.hasGear = 4;

        newcar.displayDetails();
        newbike.displayDetails();
    }
}
