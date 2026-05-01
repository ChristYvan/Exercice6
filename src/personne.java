public class personne {
    public static int nbInstances = 0;
    public int nbLocal = 0;

    public Personne() {
        nbInstances++;
        nbLocal++;
    }

}
