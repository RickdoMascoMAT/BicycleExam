import java.util.ArrayList;

public class Rental {
    private ArrayList<Bike> avalibleBikes = new ArrayList<Bike>();
    private ArrayList<Bike> rentedBikes = new ArrayList<Bike>();

    public void addMuscolarBike(String brand, String type, int year, int size, int rentNum, int numgearfront, int numGearback){
        MuscolarBike mb = new MuscolarBike(brand, type, year, size, rentNum, numgearfront, numGearback);
        avalibleBikes.add(mb);
    }

    public void addEBike(String brand, String type, int year, int size, int rentNum, String engineBrand, int enginePower, int batteryPower){
        EBike eb = new EBike(brand, type, year, size, rentNum, engineBrand, enginePower, batteryPower);
        avalibleBikes.add(eb);
    }

    public Bike findAvailBike(){

    }
}
