public class MuscolarBike extends Bike{
    private int numgearfront = 0;
    private int numgearback = 0;

    public MuscolarBike(String brand, String type, int year, int size, int rentNum, int numgearfront, int numGearback) {
        super(brand, type, year, size, rentNum);
        this.numgearfront = numgearfront;
        numgearback = numGearback;
    }

    public int getNumgearfront() {
        return numgearfront;
    }

    public void setNumgearfront(int numgearfront) {
        this.numgearfront = numgearfront;
    }

    public int getNumgearback() {
        return numgearback;
    }

    public void setNumgearback(int numgearback) {
        this.numgearback = numgearback;
    }

    @Override
    public Bike clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override
    public String toString() {
        return "MuscolarBike{" +
                super.toString() +
                "numgearfront=" + numgearfront +
                ", NumGearback=" + numgearback +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        MuscolarBike muscolarBike = (MuscolarBike) obj;
        return super.equals(obj) && numgearfront == muscolarBike.numgearfront && numgearback == muscolarBike.numgearback;
    }
}
