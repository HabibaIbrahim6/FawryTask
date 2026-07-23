class TruckSpeed implements Rule{
    @Override 
    public Violation check(Observation observation) {
        if(observation.getCarType() == CarType.TRUCK){
            if(observation.getSpeed() > 60){
            String desc = "speed of " + observation.getSpeed() + " exceeded max allowed 80";
            return new Violation(desc, desc, 300);
        }
        return null;
        }    
        return null;
    }
}