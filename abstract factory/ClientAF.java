public class ClientAF {

    public static void main(String[] args) {

        System.out.println("=== FABRIQUE ESSENCE ===");
        FabriqueVehicule fabEssence = new FabriqueVehiculeEssence();
        Scooter scooter1 = fabEssence.creerScooter();
        Automobile auto1 = fabEssence.creerAutomobile();

        scooter1.rouler();
        auto1.conduire();


        System.out.println("\n=== FABRIQUE ELECTRIQUE ===");
        FabriqueVehicule fabElectrique = new FabriqueVehiculeElectrique();
        Scooter scooter2 = fabElectrique.creerScooter();
        Automobile auto2 = fabElectrique.creerAutomobile();

        scooter2.rouler();
        auto2.conduire();
    }
}
