
//creates a normal class

class Vehicle
{
    String start;

    public void start()
    {
        System.out.println("Vehicle has started. Ready to go!");
    }
}

//using 'extends' turns 'vehicle' into a super class and c'ar' into a sub class. This lets the features of 'vehicle' be called through 'car'

class Car extends Vehicle
{
    String honk;
    
public Car()
    {
        System.out.println("vehicle-CAR, created.");
    }

    public void honk()
    {
        System.out.println("Car honks: BEEP!!");
    }
}

//using 'extends' turns 'vehicle' into a super class and 'bike' into a sub class. This lets the features of 'vehicle' be called through 'bike'

class Bike extends Vehicle
{
    String ringBell;
    
    public Bike()
    {
        System.out.println("vehicle-BIKE created.");
    }

    public void ringBell()
    {
        System.out.println("Bike rings: ring-a-ling-a-ling!");
    }
}


public class VehicleDemo
{
    public static void main(String a[])
    {

        //this makes a one time use object that cant be called by a variable

        new Car().start();
        new Car().honk();

        //this makes a multi-use object that can be called by variable 'b1'

        Bike b1 = new Bike();
        b1.start();
        b1.ringBell();
    }
}