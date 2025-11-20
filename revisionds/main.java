package revisionds;
public class main {
    public static void main(String arg[]){
        Entreprise E = new Entreprise("alo");
        Employe e1 = new Employe ("fatiha", "socoma", "0624099056", 3456, 10000);
        Employe e2 = new Employe ("rajaoui", "azli", "0645237896", 6789, 15000);
        E.ajouterEmploye(e1);
        E.ajouterEmploye(e2);
        System.out.println(E.calculerMasseSalariale());
    }
}
