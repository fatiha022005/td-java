package revisionds;
public class Directeur extends Manager {
    private int pourcentageBenefices;
    public Directeur(String nom, String adresse, String telephone, int numeroSecuriteSociale, int salaireBase, int bonusAnnuel, int pourcentageBenefices){
        super(nom, adresse, telephone, numeroSecuriteSociale, salaireBase, bonusAnnuel);
        this.pourcentageBenefices=pourcentageBenefices;
    }
    public int calculerSalaire(){
        return super.calculerSalaire()+(super.calculerSalaire()/100)*pourcentageBenefices;
    }
    public void afficherInfos(){
        super.afficherInfos();
        System.out.println(", "+pourcentageBenefices);
    }
    public void srtpourcentageBenefices(int pourcentageBenefices){
        this.pourcentageBenefices=pourcentageBenefices;
    }
    public int getpourcentageBenefices(){
        return pourcentageBenefices;
}
}
