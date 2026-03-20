package prototype;

import java.util.HashMap;
import java.util.Map;

public class RetetaMedicament {
    private String nume;
    private Map<String, Double> solutii;

    public RetetaMedicament(String nume, Map<String, Double> solutii) {
        this.nume = nume;
        this.solutii = new HashMap<>(solutii);
    }
    public RetetaMedicament(RetetaMedicament altaReteta){
        this.nume = altaReteta.nume;
        this.solutii = new HashMap<>(altaReteta.solutii);

    }

    @Override
    public String toString() {
        return "RetetaMedicament{" +
                "nume='" + nume + '\'' +
                ", solutii=" + solutii +
                '}';
    }

    public RetetaMedicament cloneaza() {
        return new RetetaMedicament(this);
    }

    public Map<String, Double> getSolutii() {
        return solutii;
    }
}
