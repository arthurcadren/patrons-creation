public class Singleton {

    // L'unique instance de la classe
    private static Singleton instance;

    // Constructeur privé pour empêcher l'instanciation
    private Singleton() {
    }

    // Méthode STATIC pour retourner l'instance unique
    public static synchronized Singleton getInstance() {
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }

    public void operation() {
        System.out.println("Méthode sur l'instance unique du Singleton.");
    }
}
