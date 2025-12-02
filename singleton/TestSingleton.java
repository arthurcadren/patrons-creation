public class TestSingleton {

    public static void main(String[] args) {

        Singleton s1 = Singleton.getInstance();
        Singleton s2 = Singleton.getInstance();

        s1.operation();

        if (s1 == s2) {
            System.out.println("Les deux références pointent vers la même instance.");
        } else {
            System.out.println("Erreur : deux instances différentes !");
        }
    }
}
