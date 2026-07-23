import java.time.LocalDate;
public class Main {
    public static void main(String[] args) {

        QuRadar radar = new QuRadar();

        radar.registerRule(new TruckSpeed());
        radar.registerRule(new seatbeltRule());
        radar.registerRule(new PrivateSpeedRule());

        Observation o1 = new Observation(
                "ABC123",
                LocalDate.now(),
                CarType.PRIVATE,
                100,
                false
        );

        radar.analyzeObservation(o1);

        System.out.println(radar.getAllPossibleFines());
        System.out.println(radar.getViolatedRulesWithCount());
    }
}