public class EBike extends Bike{
    private String engineBrand = null;
    private int enginePower = 0;
    private int batteryPower = 0;

    public EBike(String brand, String type, int year, int size, int rentNum, String engineBrand, int enginePower, int batteryPower) {
        super(brand, type, year, size, rentNum);
        this.engineBrand = engineBrand;
        this.enginePower = enginePower;
        this.batteryPower = batteryPower;
    }

    public String getEngineBrand() {
        return engineBrand;
    }

    public void setEngineBrand(String engineBrand) {
        this.engineBrand = engineBrand;
    }

    public int getEnginePower() {
        return enginePower;
    }

    public void setEnginePower(int enginePower) {
        this.enginePower = enginePower;
    }

    public int getBatteryPower() {
        return batteryPower;
    }

    public void setBatteryPower(int batteryPower) {
        this.batteryPower = batteryPower;
    }

    @Override
    public String toString() {
        return "EBike{" +
                super.toString() +
                "engineBrand='" + engineBrand + '\'' +
                ", enginePower=" + enginePower +
                ", batteryPower=" + batteryPower +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        EBike eBike = (EBike) obj;
        return super.equals(obj) && engineBrand.equals(eBike.engineBrand) && enginePower == eBike.enginePower && batteryPower == eBike.batteryPower;
    }

    @Override
    public Bike clone() throws CloneNotSupportedException {
        return super.clone();
    }
}
