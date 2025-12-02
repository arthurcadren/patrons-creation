public abstract class Fabrique {

    public abstract Produit creerProduit(String type);

    public void traiter(String type) {
        Produit p = creerProduit(type);
        p.operation();
    }
}
