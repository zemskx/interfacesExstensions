public class Car extends Vehicle implements GPS, Convertible{

    @Override
    public void move(){
        System.out.println("* Car is moving *");
    }

    @Override
    public String getType(){
        return "Машина";
    }

    @Override
    public void openroof(){
        System.out.println(brand + "open roof");
    }

    Car(String brand, int speed, int fuel){
        super(brand, speed, fuel);
    }

    @Override
    public void closeroof(){
        System.out.println(brand + "close roof");
    }

    @Override
    public String getlocation(){
        return "Координаты: 34.77, 32.42";
    }

    void honk(){
        System.out.println(brand + "is honking");
    }
}
