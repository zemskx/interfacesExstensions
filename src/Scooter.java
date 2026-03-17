public class Scooter extends Vehicle implements GPS{

    Scooter(String brand, int speed, int fuel){
        super(brand, speed, fuel);
    }

    @Override
    public void move(){
        System.out.println("* Scooter is moving *");
    }

    @Override
    public String getType(){
        return "скутер";
    }

    @Override
    public String getlocation(){
        return "location is 33.47 52.48";
    }

    void fold(){
        System.out.println(brand + "is folding");
    }
}
