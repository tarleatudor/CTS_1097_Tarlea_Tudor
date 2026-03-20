import builder.BuilderPacient;
import builder.IBuilderPacient;
import builder.Pacient;

void main(){
    IBuilderPacient builderPacient = new BuilderPacient();
    Pacient pacient = builderPacient.setNume("Matei").setAreHalat(true).setAreMicDejun(true).setArePapuciCamera(true).setArePatRabatabil(true).buildPacient();
    System.out.println(pacient);
    Pacient pacient1 =  builderPacient.setNume("Ionut").setAreHalat(true).setAreMicDejun(true).setArePapuciCamera(true).setArePatRabatabil(true).buildPacient();
    System.out.println(pacient1);
}
