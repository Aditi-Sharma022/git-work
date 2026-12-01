class Vehicle
{
    Vehicle()
    {
        System.out.println("This is Vehicle");
    }
}
class Car extends Vehicle
{
    Car()
    {
        System.out.println("This Vehicle is Car");
    }
}
class Bus extends Vehicle
{
    Bus()
    {
        System.out.println("This Vehicle is Bus");
    }
}
public class Hello
{
    public static void main(String args[])
    {
        Car obj1 = new Car();
        Bus obj2 = new Bus();
    }
}