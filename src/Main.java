public class Main {
    public static void main(String [] args){

        Vehicle[] garage = new Vehicle[3];

        garage[0] = new Car("Toyota", 0, 50);
        garage[1] = new Bycicle("Trek", 0, 50);
        garage[2] = new Scooter("Xiaomi", 0, 50);

        for(Vehicle v : garage){
            v.move();
            v.refuel(30);
            v.brake();
            if(v instanceof GPS){
                System.out.println(((GPS) v).getlocation());
            }
        }







    }
}
