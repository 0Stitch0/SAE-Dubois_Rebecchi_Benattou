package universite_paris8.iut.mdubois.killer_princess.modele;

import java.util.ArrayList;

public abstract class Piege extends Entite {
    private int cout;
    private int degat;
    private int niveau;
    private int nivMax;

    public Piege(int cout, int degat, String libelle){
        super(1,1, libelle);
        this.cout = cout;
        this.degat = degat;
        this.niveau = 1;
        this.nivMax = 3;
    }

    public int getCout(){
        return this.cout;
    }

    public int getDegat() {
        return degat;
    }

    public void setDegat(int degat) {
        this.degat = degat;
    }

    public Ennemi EnnemisLePlusProche(ArrayList<Ennemi> ennemis) {
        Ennemi eProche = ennemis.get(0);

        for (int i=1; i<ennemis.size(); i++) {

            if(ennemis.get(i).getY()<eProche.getY()){
                eProche = ennemis.get(i);
            }
        }
        return eProche;
    }

    public void amelioration(){
        this.setDegat(this.getDegat()+2);
        this.setNiveau(this.getNiveau()+1);
    }

    public int getNiveau(){
        return this.niveau;
    }

    public void setNiveau(int niveau){
        this.niveau = niveau;
    }

    public int getCoutAmelioration(){
        return this.cout;
    }

    public int getNivMax(){
        return this.nivMax;
    }

    //public abstract boolean enPlace();
}