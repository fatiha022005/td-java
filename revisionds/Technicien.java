package revisionds;
public class Technicien extends Employe{
    private int heuresSupplementaires;
    private int tauxHoraireSupplementaire;
    public Technicien(String nom, String adresse, String telephone, int numeroSecuriteSociale, int salaireBase,int heuresSupplementaires, int tauxHoraireSupplementaire) {
        super(nom, adresse, telephone, numeroSecuriteSociale, salaireBase);
        this.heuresSupplementaires = heuresSupplementaires;
        this.tauxHoraireSupplementaire = tauxHoraireSupplementaire;
    }
    public int calculerSalaire(){
        return super.calculerSalaire();
    }   
    public void afficherInfos(){
        super.afficherInfos();
        System.out.print(", "+heuresSupplementaires+", "+tauxHoraireSupplementaire+". ");
    }
    public void setheuresSupplementaires(int heuresSupplementaires){
        this.heuresSupplementaires=heuresSupplementaires;
    }
    public int getheuresSupplementaires(){
        return heuresSupplementaires;
    }
    public void settauxHoraireSupplementaire(int tauxHoraireSupplementaire){
        this.tauxHoraireSupplementaire=tauxHoraireSupplementaire;
    }
    public int gettauxHoraireSupplementaire(){
        return tauxHoraireSupplementaire;
    }
}  
    

