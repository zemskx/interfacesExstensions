      public abstract class  Vehicle {

        String brand;
        int speed;
        int fuel;

        Vehicle(String brand, int speed, int fuel){
            this.brand = brand;
            this.speed = speed;
            this.fuel = fuel;
        }

        abstract void move();
        abstract String getType();

        void refuel(int amount){
               fuel += amount;
               if(fuel > 100){
                   fuel = 100;
               }
                }

        void brake(){
            speed = 0;
        }


        }



