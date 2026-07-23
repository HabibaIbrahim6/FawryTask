class PrivateSpeedRule implements Rule {
    @Override
    public Violation check(Observation observation) {
        if (observation.getCarType() == CarType.PRIVATE && observation.getSpeed() > 80) {
            String desc = "speed of " + observation.getSpeed() + " exceeded max allowed 80";
            return new Violation(desc, desc, 300);
        }
        return null; 
    }
}