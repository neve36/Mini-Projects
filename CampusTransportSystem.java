import java.util.Scanner;
interface GPS 
{
    void trackLocation();
}

interface FareCalculator 
{
    double calculateFare(double distance);
}

class Vehicle 
{
    protected String regNo;
    protected int speed;

 public Vehicle(String regNo, int speed) 
{
        this.regNo = regNo;
        this.speed = speed;
 }
public void displayBasic() 
{
        System.out.println("Registration No : " + regNo);
        System.out.println("Speed           : " + speed + " km/hr");
  }
}

class Bus extends Vehicle implements GPS, FareCalculator 
{
    private int seats;

public Bus(String regNo, int speed, int seats) 
{
        super(regNo, speed);
        this.seats = seats;
  }

 @Override
public void trackLocation() 
{
        System.out.println("GPS Status      : Bus location tracked");
 }

 @Override
 public double calculateFare(double distance) 
{
        return distance * 5.0;
 }

 public void display(double distance)
 {
        System.out.println("\n--- BUS DETAILS ---");
        displayBasic();
        System.out.println("Seats           : " + seats);
        trackLocation();
        System.out.println("Fare            : " + calculateFare(distance) + " /- ");
    }
}

class Bike extends Vehicle 
{
    private boolean helmetRequired;

 public Bike(String regNo, int speed, boolean helmetRequired) 
{
        super(regNo, speed);
        this.helmetRequired = helmetRequired;
 }

    public void display() {
        System.out.println("\n--- BIKE DETAILS ---");
        displayBasic();
        System.out.println("Helmet Required : " + helmetRequired);
    }
}

class Car extends Vehicle 
{
    protected String fuelType;

    public Car(String regNo, int speed, String fuelType) 
    {
        super(regNo, speed);
        this.fuelType = fuelType;
    }
}

class ElectricCar extends Car implements GPS, FareCalculator 
{
    private int battery;

    public ElectricCar(String regNo, int speed, String fuelType, int battery) 
    {
        super(regNo, speed, fuelType);
        this.battery = battery;
    }

    @Override
    public void trackLocation() 
    {
        System.out.println("GPS Status      : Electric car tracked");
    }

    @Override
    public double calculateFare(double distance) 
    {
        return distance * 8.0;
    }

    public void display(double distance) 
    {
        System.out.println("\n--- ELECTRIC CAR DETAILS ---");
        displayBasic();
        System.out.println("Fuel Type       : " + fuelType);
        System.out.println("Battery         : " + battery + "%");
        trackLocation();
        System.out.println("Fare            : " + calculateFare(distance) + " /- ");
    }
}

public class CampusTransportSystem 
{
    public static void main(String[] args) 
{
        Scanner sc = new Scanner(System.in);

        System.out.println("===== CAMPUS TRANSPORT MANAGEMENT SYSTEM =====");
        System.out.println("1. Bus");
        System.out.println("2. Bike");
        System.out.println("3. Electric Car");

        System.out.print("Enter Your Choice: ");
        int choice = sc.nextInt();
        sc.nextLine(); 

        switch (choice) 
	{

            case 1:
                System.out.print("Enter Vehicle Registration No: ");
                String bReg = sc.nextLine();

                System.out.print("Enter Speed (km/hr): ");
                int bSpeed = sc.nextInt();

                System.out.print("Enter Number of Seats: ");
                int seats = sc.nextInt();

                System.out.print("Enter Distance (km): ");
                double bDist = sc.nextDouble();

                Bus bus = new Bus(bReg, bSpeed, seats);
                bus.display(bDist);
                break;

            case 2:
                System.out.print("Enter Vehicle Registration No: ");
                String bikeReg = sc.nextLine();

                System.out.print("Enter Speed (km/hr): ");
                int bikeSpeed = sc.nextInt();

                System.out.print("Helmet Required (true/false): ");
                boolean helmet = sc.nextBoolean();

                Bike bike = new Bike(bikeReg, bikeSpeed, helmet);
                bike.display();
                break;

            case 3:
                System.out.print("Enter Vehicle Registration No: ");
                String eReg = sc.nextLine();

                System.out.print("Enter Speed (km/hr): ");
                int eSpeed = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Fuel Type: ");
                String fuel = sc.nextLine();

                System.out.print("Enter Battery Percentage: ");
                int battery = sc.nextInt();

                System.out.print("Enter Distance (km): ");
                double eDist = sc.nextDouble();

                ElectricCar ec = new ElectricCar(eReg, eSpeed, fuel, battery);
                ec.display(eDist);
                break;

            default:
                System.out.println("Invalid Choice!");
        }

        sc.close();
    }
}