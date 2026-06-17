package universite_paris8.iut.mdubois.killer_princess.modele;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.DoubleBinding;
import javafx.beans.property.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableMap;
import java.util.ArrayList;
import static java.lang.reflect.Array.set;

public abstract class Ennemi extends EnMouvement{

    private Jeu partie;
    private Carte carte;
    private IntegerProperty vie;
    private int deplX = -1; //va vers la droite sinon -1 pour aller vers la gauche
    private int deplY = 0; //pour aller en haut ou en bas
    private boolean esquive;
    private int prime;

    public Ennemi(double x, double y, Jeu partie, int vie, int degats, String nom, double vitesse, int prime) {
        super(x, y, partie, vie, degats, nom, vitesse, prime);
        this.prime = prime;
        this.partie = partie;
        carte = partie.getCarte();
        esquive = false;
        this.vie = new SimpleIntegerProperty(vie);
    }

    public void mouvementAutoVersObjctif(){
        //fair e un if si incincible pas attaque
        super.mouvementBFS();
    }

    public void enleverPdv(int degats){
//        if(degats>0){
//            this.vie.set(this.vie.get()-degats);
//        }else{
//            System.out.println("valeur invalide");
//        }
        if(degats > 0){
            System.out.println("Avant : " + this.vie.get());
            this.vie.set(this.vie.get() - degats);
            System.out.println("Après : " + this.vie.get());
        }
    }

    public void setPdv(int pdv){
        this.vie.set(pdv);
    }

    public IntegerProperty pdvProperty(){
        return vie;
    }

    public int getVie(){
        return vie.get();
    }

    public boolean estMort(){
        return this.vie.get()<=0;
    }

    // abstract public attaqueSpeen(); //methode obligatoire pour ennemie car elle sont diff pour chaque Ennemi
}
