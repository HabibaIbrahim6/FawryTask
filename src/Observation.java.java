import java.time.LocalDate;

 class Observation{
    private String plateNumber ;
    private LocalDate date;
    private CarType carType; // truck || Bus || Private 
    private double speed ;
    private boolean seatbeltFastened;

    public Observation(String plateNumber, LocalDate date,
                       CarType carType, double speed,
                       boolean seatbeltFastened) {

        this.plateNumber = plateNumber;
        this.date = date;
        this.carType = carType;
        this.speed = speed;
        this.seatbeltFastened = seatbeltFastened;
}

    public String getPlateNumber(){
        return plateNumber;
    }
    public double getSpeed() {
         return speed;
    }
    public CarType getCarType(){
        return carType;
    }
    public boolean isSeatbeltFastened() {
    return seatbeltFastened;
}
}