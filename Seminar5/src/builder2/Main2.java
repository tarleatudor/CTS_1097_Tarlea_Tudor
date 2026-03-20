import builder2.BuilderPacient;
import builder2.IBuilderPacient;
import builder2.Pacient;

void main(){
    IBuilderPacient builderPacient = new BuilderPacient();
    Pacient pacient = builderPacient.setNume("Matei").setAreHalat(true).setAreMicDejun(true).setArePapuciCamera(true).setArePatRabatabil(true).buildPacient();
    System.out.println(pacient);
    Pacient pacient1 =  builderPacient.setNume("Ionut").setAreHalat(true).setAreMicDejun(true).setArePapuciCamera(true).setArePatRabatabil(true).buildPacient();
    System.out.println(pacient1);
}
