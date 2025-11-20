package revisionds;
public class Manager extends Employe{
    private int bonusAnnuel;
    public Manager(String nom, String adresse, String telephone, int numeroSecuriteSociale, int salaireBase, int bonusAnnuel){
        super(nom,adresse,telephone,numeroSecuriteSociale,salaireBase);
        this.bonusAnnuel= bonusAnnuel;
    }
    public int calculerSalaire(){
        return super.calculerSalaire()+bonusAnnuel;
    }
    public void afficherInfos(){
        super.afficherInfos();
        System.out.println(", "+bonusAnnuel+". ");
    }
    public void setbonusAnnuel(int bonusAnnuel){
        this.bonusAnnuel=bonusAnnuel;
    }
    public int getbonusAnnuel(){
        return bonusAnnuel;
    }
}
