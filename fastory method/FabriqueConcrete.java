public class FabriqueConcrete extends Fabrique {

    @Override
    public Produit creerProduit(String type) {
        return switch (type) {
            case "A" -> new ProduitA();
            case "B" -> new ProduitB();
            case "C" -> new ProduitC();
            default -> throw new IllegalArgumentException("Type de produit inconnu : " + type);
        };
    }
}
