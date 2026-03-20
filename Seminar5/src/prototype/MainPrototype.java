import prototype.RetetaMedicament;

void main(){
    RetetaMedicament retetaMedicament = new RetetaMedicament("medicament1", Map.of("Solutie1", 150.05, "Solutie2", 25.6));
    RetetaMedicament copieRetetaMedicament = retetaMedicament.cloneaza();

    System.out.println(retetaMedicament==copieRetetaMedicament);
    System.out.println(retetaMedicament);
    System.out.println(copieRetetaMedicament);

    retetaMedicament.getSolutii().put("solutie", 23.1);
    System.out.println(retetaMedicament);
    System.out.println(copieRetetaMedicament);
}