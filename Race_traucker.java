class Car {
   private int year;
   private String make;
   private int speed;

    Car(int year, String make, int speed){
      
        this.year=year;
        this.make=make;
        this.speed=speed;


    }
   public int getyear()
   {
    return year;
   }
    public String getmake()
   {
    return make;
   }
    public int getspeed()
   {
    return speed;
   }
   public void accelerate() {
        speed = speed + 1; 
    }

}

public class Race_traucker {
    public static void main(String[] args) {
        Car myobj = new Car(2024, "Toyota", 15);
        System.out.println("make:" + myobj.getmake());
        System.out.println("year:" + myobj.getyear());
        System.out.println("speed:" + myobj.getspeed());

        System.out.println("after acceleration speed is:");
        myobj.accelerate();
        System.out.println("acc:" + myobj.getspeed());

    }

}
