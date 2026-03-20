package builder2;

public class BuilderPacient implements IBuilderPacient {
    private boolean arePatRabatabil;
    private boolean areMicDejun;
    private boolean arePapuci;
    private boolean areHalat;
    private String nume;


    public BuilderPacient() {

        this.arePatRabatabil = false;
        this.areMicDejun = false;
        this.arePapuci = false;
        this.areHalat = false;
        this.nume = "";
    }

    @Override
    public Pacient buildPacient() {
        return new Pacient(this.arePatRabatabil, this.areMicDejun, this.arePapuci, this.areHalat, this.nume);
    }

    @Override
    public IBuilderPacient setArePatRabatabil(boolean arePatRabatabil) {
        this.arePatRabatabil = arePatRabatabil;
        return this;
    }

    @Override
    public IBuilderPacient setAreMicDejun(boolean areMicDejun) {
        this.areMicDejun = areMicDejun;
        return this;
    }

    @Override
    public IBuilderPacient setArePapuciCamera(boolean arePapuciCamera) {
        this.arePapuci = arePapuciCamera;
        return this;
    }

    @Override
    public IBuilderPacient setAreHalat(boolean areHalat) {
        this.areHalat = areHalat;
        return this;
    }

    @Override
    public IBuilderPacient setNume(String nume) {
        this.nume = nume;
        return this;
    }
}
