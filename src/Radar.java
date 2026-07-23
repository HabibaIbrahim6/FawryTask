import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

 class QuRadar {
    private List<Rule> rules;
    private List<Fine> issuedFines;
    private Map<String, Integer> violatedRuleCounts;

    public QuRadar() {
    rules = new ArrayList<>();
    issuedFines = new ArrayList<>();
    violatedRuleCounts = new HashMap<>();
}

   
    public void registerRule(Rule rule) {
        rules.add(rule);
    }

   
    public List<Violation> analyzeObservation(Observation observation) {
        List<Violation> violations = new ArrayList<>();

        for (Rule rule : rules) {
            Violation v = rule.check(observation);
            
            if (v != null) {
                violations.add(v);
                
              
                String ruleName = v.getRuleName();
                violatedRuleCounts.put(ruleName, violatedRuleCounts.getOrDefault(ruleName, 0) + 1);
            }
        }

        if (!violations.isEmpty()) {
            Fine fine = new Fine(observation.getPlateNumber(), violations);
            issuedFines.add(fine);
            fine.printFine();
        }

        return violations; 
    }

    public Map<String, Integer> getAllPossibleFines() {
        Map<String, Integer> finesSummary = new HashMap<>();
        for (Fine fine : issuedFines) {
            finesSummary.put(fine.getPlateNumber(), fine.getTotalAmount());
        }
        return finesSummary;
    }

    public Map<String, Integer> getViolatedRulesWithCount() {
        return violatedRuleCounts;
    }
}