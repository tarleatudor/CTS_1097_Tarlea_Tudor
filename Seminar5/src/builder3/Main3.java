import builder3.Pacient;

void main(){

        // Builder pentru primul pacient
        Pacient.builderPacient builder1 = new Pacient.builderPacient();
        Pacient pacient = builder1
                .setNume("Matei")
                .setAreHalat(true)
                .setAreMicDejun(true)
                .setArePapuci(true)
                .setArePatRabatabil(true)
                .buildPacient();

        System.out.println(pacient);

        // Builder separat pentru al doilea pacient (best practice)
        Pacient.builderPacient builder2 = new Pacient.builderPacient();
        Pacient pacient1 = builder2
                .setNume("Ionut")
                .setAreHalat(true)
                .setAreMicDejun(true)
                .setArePapuci(true)
                .setArePatRabatabil(true)
                .buildPacient();

        System.out.println(pacient1);
}