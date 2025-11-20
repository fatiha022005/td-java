package revisionds;

import java.util.ArrayList;

public class Entreprise {
    private String nom;
    private ArrayList<Employe> employes;
    public Entreprise(String nom){
        this.nom=nom; 
        employes= new ArrayList<>();
    }
    public void ajouterEmploye(Employe e){
        employes.add(e);
    }

    public void afficherInfos(){
        
        System.out.print(nom);
        for(Employe e : employes){
            e.afficherInfos();
        }

    }
    public int calculerMasseSalariale(){
        int result = 0;
        for(Employe e : employes){
            result += e.calculerSalaire();
        }
        return result;
    }
    public void setnom(String nom){
        this.nom=nom;
    }
    public String getnom(){
        return nom;
    }
    public void setemployes(ArrayList<Employe> employes){
        this.employes=employes;
    }
    public ArrayList<Employe> getemployes(){
        return employes;
    
}}
