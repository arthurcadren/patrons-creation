public class Client {
    public static void main(String[] args) {

        Fabrique fabrique = new FabriqueConcrete();

        fabrique.traiter("A");
        fabrique.traiter("B");
        fabrique.traiter("C");
    }
}
