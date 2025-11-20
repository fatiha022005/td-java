package revisionds;
public class Employe {
        private String nom;
        private String adresse;
        private String telephone;
        private int numeroSecuriteSociale;
        private int salaireBase;
    public Employe(String nom,String adresse,String telephone,int numeroSecuriteSociale,int salaireBase){
        this.nom=nom;
        this.adresse=adresse;
        this.telephone=telephone;
        this.numeroSecuriteSociale=numeroSecuriteSociale;
        this.salaireBase=salaireBase;
    }
    public void afficherInfos(){
        System.out.print(nom+", "+adresse+", "+telephone+", "+numeroSecuriteSociale+", "+salaireBase+"DH. ");
    }
    public int calculerSalaire(){
        return salaireBase;
    }
    public void setSalaireBase(int salaireBase){
        this.salaireBase=salaireBase;
    }
    public void setnom(String nom){
        this.nom=nom;
    }
    public String getnom(){
        return nom;
    }
    public void settelephone(String telephone){
        this.telephone=telephone;
    }
    public String gettelephone(){
        return telephone;
    }
    public void setnumeroSecuriteSociale(int numeroSecuriteSociale){
        this.numeroSecuriteSociale=numeroSecuriteSociale;
    }
    public int getnumeroSecuriteSociale(){
        return numeroSecuriteSociale;
    }
 }