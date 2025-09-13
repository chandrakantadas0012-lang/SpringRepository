package Demo;

sealed class Sample permits BatteryCar, BatteryBike
{
public void run()
{
System.out.println("Running using Battery");
}
}
non-sealed class BatteryCar extends Sample
{
public void run()
{
System.out.println("Running Car by using Battery");
}
}
non-sealed class BatteryBike extends Sample
{
public void run()
{
System.out.println("Running Bike by using Battery");
}
}

