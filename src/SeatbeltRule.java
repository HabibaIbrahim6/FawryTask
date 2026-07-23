class seatbeltRule implements Rule{
    @Override
    public
    Violation check(Observation observation){
        if(observation.isSeatbeltFastened() == false){
           return new Violation(
        "Seatbelt Rule",
        "Seatbelt not fastened",
        100
);
        }
        return null;
    }
}