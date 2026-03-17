public class Bycicle extends Vehicle{

    Bycicle(String brand, int speed, int fuel){
        super(brand, speed, fuel);
    }

    @Override
    public void move(){
        System.out.println("* Bycicle is moving *");
    }

    @Override
    public String getType(){
        return "велосипед";
    }

    void ringbell(){
        System.out.println(brand + "is ring belling");
    }

}
