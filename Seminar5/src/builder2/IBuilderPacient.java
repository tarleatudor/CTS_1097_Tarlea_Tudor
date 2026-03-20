package builder2;

public interface IBuilderPacient {
    Pacient buildPacient(); //method used for implementing the Pacient
    IBuilderPacient setArePatRabatabil(boolean arePatRabatabil);
    IBuilderPacient setAreMicDejun(boolean areMicDejun);
    IBuilderPacient setArePapuciCamera(boolean arePapuciCamera);
    IBuilderPacient setAreHalat(boolean areHalat);
    IBuilderPacient setNume(String nume);
}
